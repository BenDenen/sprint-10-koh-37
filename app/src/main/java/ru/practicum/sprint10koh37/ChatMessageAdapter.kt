package ru.practicum.sprint10koh37

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Locale

class ChatMessageAdapter(
    private val messages: List<ChatMessage>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        when (viewType) {
            CURRENT_USER -> {
                val rootView =
                    LayoutInflater.from(parent.context).inflate(R.layout.current_chat_message_item, parent, false)
                return CurrentChatMessageViewHolder(rootView)
            }

            ANOTHER_USER -> {
                val rootView =
                    LayoutInflater.from(parent.context).inflate(R.layout.another_chat_message_item, parent, false)
                return AnotherChatMessageViewHolder(rootView)
            }

            else -> throw IllegalArgumentException("Мы еще не доросли")
        }

    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is CurrentChatMessageViewHolder) {
            holder.bind(messages[position])
        } else if (holder is AnotherChatMessageViewHolder) {
            holder.bind(messages[position])
        }
    }

    override fun getItemCount() = messages.size

    override fun getItemViewType(position: Int): Int {
        return when (messages[position].userId) {
            ChatMessage.CURRENT_USER_ID -> CURRENT_USER
            ChatMessage.ANOTHER_USER_ID -> ANOTHER_USER
            else -> throw IllegalArgumentException("Мы еще не доросли")
        }
    }

    companion object {

        const val CURRENT_USER = 0
        const val ANOTHER_USER = 1
    }
}

class CurrentChatMessageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    val tvMessage: TextView = itemView.findViewById(R.id.tv_message)
    val tvTime: TextView = itemView.findViewById(R.id.tv_time)
    val ivStatus: ImageView = itemView.findViewById(R.id.iv_status)

    val dataFormatter = SimpleDateFormat("h:mm", Locale.getDefault())

    fun bind(message: ChatMessage) {
        tvMessage.text = message.text
        tvTime.text = dataFormatter.format(message.date)
        ivStatus.setImageResource(
            when (message.state) {
                State.SENT -> R.drawable.ic_sent
                State.DELIVERED -> R.drawable.ic_delivered
                State.SHOWN -> R.drawable.ic_read
            }
        )
    }
}

class AnotherChatMessageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    val tvMessage: TextView = itemView.findViewById(R.id.tv_message)
    val tvTime: TextView = itemView.findViewById(R.id.tv_time)

    val dataFormatter = SimpleDateFormat("h:mm", Locale.getDefault())

    fun bind(message: ChatMessage) {
        tvMessage.text = message.text
        tvTime.text = dataFormatter.format(message.date)
    }
}