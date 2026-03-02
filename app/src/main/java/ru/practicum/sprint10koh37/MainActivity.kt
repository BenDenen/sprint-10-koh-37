package ru.practicum.sprint10koh37

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.RecyclerView
import ru.practicum.sprint10koh37.ChatMessage.Companion.ANOTHER_USER_ID
import ru.practicum.sprint10koh37.ChatMessage.Companion.CURRENT_USER_ID
import java.util.Date

class MainActivity : AppCompatActivity() {

    private val messagesList: MutableList<ChatMessage> = mutableListOf()
    private val messages: MutableList<Message> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val imeInsert = insets.getInsets(WindowInsetsCompat.Type.ime())
            val bottom = if (imeInsert.bottom > 0) {
                imeInsert.bottom
            } else {
                systemBars.bottom
            }
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, bottom)
            insets
        }

        val etMessage = findViewById<EditText>(R.id.et_message)
        val ivAction = findViewById<ImageView>(R.id.iv_action)

        etMessage.doAfterTextChanged { text ->
            if (text.isNullOrBlank()) {
                ivAction.setImageResource(R.drawable.ic_audio)
            } else {
                ivAction.setImageResource(R.drawable.ic_send)
            }
        }

        val adapter = ChatMessageAdapter(messagesList)

        ivAction.setOnClickListener {
            if(!etMessage.text.isNullOrBlank()) {
                messagesList.add(
                    ChatMessage(
                        text = etMessage.text.toString(),
                        date = Date(),
                        state = State.SENT,
                        userId = CURRENT_USER_ID
                    )
                )
                messages.add(
                    Message.CurrentUserMessage(
                        text = etMessage.text.toString(),
                        date = Date(),
                        state = State.SENT,
                        userId = CURRENT_USER_ID
                    )
                )
                adapter.notifyDataSetChanged()
                ivAction.postDelayed({
                    messagesList.add(
                        ChatMessage(
                            text = "ответ " + etMessage.text.toString(),
                            date = Date(),
                            state = State.SENT,
                            userId = ANOTHER_USER_ID
                        )
                    )
                    messages.add(
                        Message.AnotherUserMessage(
                            text = "ответ " + etMessage.text.toString(),
                            date = Date(),
                            userId = ANOTHER_USER_ID
                        )
                    )
                    adapter.notifyDataSetChanged()
                }, 200)
            }
        }
        val rvItems = findViewById<RecyclerView>(R.id.rv_items)

        rvItems.adapter = adapter
    }
}

sealed class Message {
    data class CurrentUserMessage(
        val text: String,
        val date: Date,
        val state: State,
        val userId: Int
    ):Message()

    data class AnotherUserMessage(
        val text: String,
        val date: Date,
        val userId: Int
    ):Message()
}

data class ChatMessage(
    val text: String,
    val date: Date,
    val state: State,
    val userId: Int
) {
    companion object {
        const val CURRENT_USER_ID = 0
        const val ANOTHER_USER_ID = 1
    }
}

enum class State {
    SENT, DELIVERED, SHOWN
}

