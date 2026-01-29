package com.example.app

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class ChatMessage(
    val id: String,
    val fromMe: Boolean,
    val text: String
)

class ChatViewModel : ViewModel() {

    // groupId -> list of messages
    private val _messagesByGroup =
        MutableStateFlow<Map<String, List<ChatMessage>>>(emptyMap())
    val messagesByGroup: StateFlow<Map<String, List<ChatMessage>>> = _messagesByGroup

    fun getMessages(groupId: String): List<ChatMessage> =
        _messagesByGroup.value[groupId] ?: emptyList()

    fun sendMessage(groupId: String, text: String) {
        if (text.isBlank()) return
        val current = _messagesByGroup.value[groupId] ?: emptyList()
        val newMsg = ChatMessage(
            id = (current.size + 1).toString(),
            fromMe = true,
            text = text.trim()
        )
        _messagesByGroup.value = _messagesByGroup.value.toMutableMap().apply {
            this[groupId] = current + newMsg
        }
    }
}


