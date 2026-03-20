package com.dremdr.tutor.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dremdr.tutor.ui.components.QuizOption
import com.dremdr.tutor.ui.components.QuizOptionState
import com.dremdr.tutor.ui.viewmodels.QuizViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    moduleId: Int,
    disciplina: String,
    onBack: () -> Unit,
    quizViewModel: QuizViewModel = viewModel()
) {
    val uiState by quizViewModel.uiState.collectAsState()

    LaunchedEffect(moduleId, disciplina) {
        quizViewModel.loadQuestion(moduleId, disciplina)
    }

    val disciplinaName = when (disciplina) {
        "H" -> "Histología"
        "F" -> "Fisiología"
        "B" -> "Bioquímica"
        "G" -> "Genética"
        else -> disciplina
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quiz · $disciplinaName") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                uiState.error != null -> {
                    ErrorState(
                        message = uiState.error!!,
                        onRetry = { quizViewModel.loadQuestion(moduleId, disciplina) },
                        modifier = Modifier.align(Alignment.Center).padding(16.dp)
                    )
                }

                uiState.question != null -> {
                    val question = uiState.question!!
                    val labels = listOf("A", "B", "C", "D", "E")

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Score indicator
                        if (uiState.totalAnswered > 0) {
                            LinearProgressIndicator(
                                progress = { uiState.correctAnswers.toFloat() / uiState.totalAnswered },
                                modifier = Modifier.fillMaxWidth(),
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                            Text(
                                text = "${uiState.correctAnswers}/${uiState.totalAnswered} correctas",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        // Question card
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer
                            )
                        ) {
                            Text(
                                text = question.pregunta,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(16.dp)
                            )
                        }

                        // Options
                        question.opciones.forEachIndexed { index, opcion ->
                            val state = when {
                                uiState.selectedOptionId == null -> QuizOptionState.IDLE
                                opcion.id == question.respuestaCorrecta -> QuizOptionState.CORRECT
                                opcion.id == uiState.selectedOptionId -> QuizOptionState.INCORRECT
                                else -> QuizOptionState.IDLE
                            }
                            QuizOption(
                                label = labels.getOrElse(index) { (index + 1).toString() },
                                text = opcion.texto,
                                state = state,
                                enabled = uiState.selectedOptionId == null,
                                onClick = { quizViewModel.selectOption(opcion.id) }
                            )
                        }

                        // Feedback after answering
                        if (uiState.selectedOptionId != null) {
                            val isCorrect = uiState.selectedOptionId == question.respuestaCorrecta
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isCorrect)
                                        MaterialTheme.colorScheme.tertiaryContainer
                                    else
                                        MaterialTheme.colorScheme.errorContainer
                                )
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = if (isCorrect) "¡Correcto!" else "Incorrecto",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isCorrect)
                                            MaterialTheme.colorScheme.onTertiaryContainer
                                        else
                                            MaterialTheme.colorScheme.onErrorContainer
                                    )
                                    if (question.explicacion.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = question.explicacion,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (isCorrect)
                                                MaterialTheme.colorScheme.onTertiaryContainer
                                            else
                                                MaterialTheme.colorScheme.onErrorContainer
                                        )
                                    }
                                }
                            }

                            Button(
                                onClick = { quizViewModel.loadQuestion(moduleId, disciplina) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Siguiente pregunta")
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun ErrorState(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "No se pudo cargar la pregunta",
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = message,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Button(onClick = onRetry) {
            Text("Reintentar")
        }
    }
}
