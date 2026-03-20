package com.dremdr.tutor.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dremdr.tutor.data.api.ApiClient
import com.dremdr.tutor.data.models.QuizQuestion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class QuizUiState(
    val isLoading: Boolean = false,
    val question: QuizQuestion? = null,
    val selectedOptionId: String? = null,
    val error: String? = null,
    val correctAnswers: Int = 0,
    val totalAnswered: Int = 0
)

class QuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    fun loadQuestion(moduleId: Int, disciplina: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                question = null,
                selectedOptionId = null,
                error = null
            )
            try {
                val question = ApiClient.api.getQuestion(modulo = moduleId, disciplina = disciplina)
                _uiState.value = _uiState.value.copy(isLoading = false, question = question)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Error desconocido"
                )
            }
        }
    }

    fun selectOption(optionId: String) {
        val current = _uiState.value
        if (current.selectedOptionId != null || current.question == null) return
        val isCorrect = optionId == current.question.respuestaCorrecta
        _uiState.value = current.copy(
            selectedOptionId = optionId,
            correctAnswers = if (isCorrect) current.correctAnswers + 1 else current.correctAnswers,
            totalAnswered = current.totalAnswered + 1
        )
    }
}
