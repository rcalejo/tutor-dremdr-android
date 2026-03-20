package com.dremdr.tutor.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dremdr.tutor.data.api.ApiClient
import com.dremdr.tutor.data.models.ChatMessage
import com.dremdr.tutor.data.models.ChatRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
    val isSending: Boolean = false,
    val error: String? = null
)

class ChatViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    fun sendMessage(text: String, moduleId: Int) {
        if (text.isBlank() || _uiState.value.isSending) return

        val userMessage = ChatMessage(role = "user", content = text)
        _uiState.value = _uiState.value.copy(
            messages = _uiState.value.messages + userMessage,
            isSending = true,
            error = null
        )

        viewModelScope.launch {
            try {
                val response = ApiClient.api.chat(
                    ChatRequest(pregunta = text, modulo = moduleId)
                )
                val assistantMessage = ChatMessage(role = "assistant", content = response.respuesta)
                _uiState.value = _uiState.value.copy(
                    messages = _uiState.value.messages + assistantMessage,
                    isSending = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isSending = false,
                    error = "No se pudo enviar el mensaje: ${e.message}"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
