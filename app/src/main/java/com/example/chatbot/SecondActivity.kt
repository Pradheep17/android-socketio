package com.example.chatbot

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SecondActivity: AppCompatActivity() {
    private lateinit var chatHistoryAdapter: MessageAdapter

    data class ChatMessage(val message: String, val isUser: Boolean)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.chat_activity)

        val chatMessages = mutableListOf<ChatMessage>()
        // Dummy data (replace with your desired logic)
        chatMessages.addAll(
            listOf(
                ChatMessage("Hi! How are you?", false),
                ChatMessage("I'm doing well, thanks for asking! What about you?", true),
                ChatMessage("Great! Just enjoying chatting with you.", false),
            )
        )

        val recyclerView = findViewById<RecyclerView>(R.id.chat_history)
        recyclerView.setHasFixedSize(true)
        val layoutManager =
            LinearLayoutManager(this@SecondActivity, LinearLayoutManager.VERTICAL, false)
        recyclerView.layoutManager = layoutManager
        recyclerView.adapter = MessageAdapter(chatMessages)
//        val homeListAdapter =
//            MessageAdapter(chatMessages)
//        homeListAdapter.notifyDataSetChanged()

        val sendButton = findViewById<Button>(R.id.send_button)
        val messageEditText = findViewById<EditText>(R.id.message_edit_text)
        sendButton.setOnClickListener {
            Log.e("sendButton","sendButtonsendButtonsendButton")
            val message = messageEditText.text.toString()
            if (message.isNotEmpty()) {
                // You can add message sender information here
                // (e.g., username, timestamp)
                chatMessages.add(ChatMessage(message, true))
                println(">>>kk$chatMessages")
                recyclerView.adapter = MessageAdapter(chatMessages)
                homeListAdapter.notifyDataSetChanged()
                messageEditText.text.clear()
            }
        }
    }

}