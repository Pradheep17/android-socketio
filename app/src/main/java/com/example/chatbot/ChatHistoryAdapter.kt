package com.example.chatbot

import android.R
import android.graphics.Color
import android.net.Uri
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class MessageAdapter(private val messages: List<SecondActivity.ChatMessage>) : RecyclerView.Adapter<MessageAdapter.InnerViewHolder>() {
    class InnerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val messageTextView: TextView = itemView.findViewById(com.example.chatbot.R.id.message_text)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InnerViewHolder {
        println(">>.:${"message"}")
//        val view = LayoutInflater.from(parent.context).inflate(R.layout.chat_message_item, parent, false)
        val view: View = LayoutInflater
            .from(parent.getContext())
            .inflate(
                com.example.chatbot.R.layout.chat_message_item,
                parent, false
            )
        return InnerViewHolder(view)
    }

    override fun onBindViewHolder(holder: InnerViewHolder, position: Int) {
        val message = messages[position]
        println(">>.:${message}")

        holder.messageTextView.text = message.message
        if (message.isUser) {
            holder.messageTextView.gravity = Gravity.END
        } else {
            holder.messageTextView.gravity = Gravity.START
            // Load and display profile picture if available

        }
        val color = if (position % 2 == 0) {
            holder.messageTextView.context.getColor(R.color.white) // Color for even positions
        } else {
            holder.messageTextView.context.getColor(R.color.holo_green_light) // Color for odd positions
    }
        holder.messageTextView.setBackgroundColor(color)

//        holder.imageView.setImageURI(Uri.parse("https://lh3.googleusercontent.com/a/ACg8ocLhIdeM18X1_8ioo0ZhcCzvzqnN2d-lLGtNss6VYvtCbg=s192-c-mo"))
    }

    override fun getItemCount(): Int = messages.size
}