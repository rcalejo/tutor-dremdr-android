package com.dremdr.tutor.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dremdr.tutor.data.ModulesData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModuleScreen(
    moduleId: Int,
    onQuizClick: (String) -> Unit,
    onChatClick: () -> Unit,
    onBack: () -> Unit
) {
    val module = ModulesData.getModule(moduleId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(module?.nombre ?: "Módulo $moduleId") },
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
        if (module == null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Módulo no encontrado")
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header card
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = module.iconEmoji,
                        fontSize = 48.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = "Módulo ${module.id}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = module.nombre,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    Text(
                        text = module.descripcion,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        module.disciplinas.forEach { disc ->
                            ModuleDisciplinaChip(disciplina = disc)
                        }
                    }
                }
            }

            // Quiz section
            Text(
                text = "Practicar con Quiz",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Selecciona una disciplina para responder preguntas de opción múltiple generadas por IA.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            module.disciplinas.forEach { disciplina ->
                val (name, color) = disciplinaInfo(disciplina)
                OutlinedButton(
                    onClick = { onQuizClick(disciplina) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = color)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Quiz,
                        contentDescription = null,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text("Quiz de $name")
                }
            }

            HorizontalDivider()

            // Chat section
            Text(
                text = "Consultar al Tutor",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Haz preguntas al tutor RAG sobre los contenidos de este módulo.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Button(
                onClick = onChatClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Filled.Chat,
                    contentDescription = null,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text("Abrir Chat con el Tutor")
            }
        }
    }
}

@Composable
private fun ModuleDisciplinaChip(disciplina: String) {
    val (label, color) = disciplinaInfo(disciplina)
    SuggestionChip(
        onClick = {},
        label = { Text(label, style = MaterialTheme.typography.labelSmall) },
        colors = SuggestionChipDefaults.suggestionChipColors(
            containerColor = color.copy(alpha = 0.15f),
            labelColor = color
        )
    )
}

@Composable
private fun disciplinaInfo(disciplina: String): Pair<String, androidx.compose.ui.graphics.Color> {
    return when (disciplina) {
        "H" -> "Histología" to MaterialTheme.colorScheme.primary
        "F" -> "Fisiología" to MaterialTheme.colorScheme.secondary
        "B" -> "Bioquímica" to MaterialTheme.colorScheme.tertiary
        "G" -> "Genética" to MaterialTheme.colorScheme.error
        else -> disciplina to MaterialTheme.colorScheme.outline
    }
}
