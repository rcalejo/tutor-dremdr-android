package com.dremdr.tutor.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Module(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val disciplinas: List<String>,
    val iconEmoji: String = ""
)

@Serializable
data class QuizQuestion(
    val id: String,
    val pregunta: String,
    val opciones: List<QuizOption>,
    val respuestaCorrecta: String,
    val explicacion: String,
    val videoUrl: String? = null,
    val imagenUrl: String? = null
)

@Serializable
data class QuizOption(
    val id: String,
    val texto: String
)

@Serializable
data class ChatMessage(
    val role: String,
    val content: String
)

@Serializable
data class ChatRequest(
    val pregunta: String,
    val modulo: Int? = null,
    val disciplina: String? = null
)

@Serializable
data class ChatResponse(
    val respuesta: String,
    val fuentes: List<String> = emptyList()
)

@Serializable
data class QuizResult(
    val questionId: String,
    val selectedOptionId: String,
    val correct: Boolean
)
