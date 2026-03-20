package com.dremdr.tutor.data

import com.dremdr.tutor.data.models.Module

/**
 * Datos locales de los 6 módulos UC12 DREMDR 2026.
 * Se usan como fallback si el backend no responde.
 */
object ModulesData {

    val modules = listOf(
        Module(
            id = 1,
            nombre = "Biología del Desarrollo",
            descripcion = "Fertilización, gastrulación, implantación, desarrollo cardiovascular y urogenital, anomalías congénitas",
            disciplinas = listOf("G", "H", "F"),
            iconEmoji = "\uD83E\uDDEC" // DNA emoji
        ),
        Module(
            id = 2,
            nombre = "Sistema Digestivo",
            descripcion = "Motilidad gastrointestinal, secreción gástrica y pancreática, digestión y absorción",
            disciplinas = listOf("H", "F", "B"),
            iconEmoji = "\uD83C\uDF4E" // apple
        ),
        Module(
            id = 3,
            nombre = "Nutrición y Metabolismo",
            descripcion = "Bases bioquímicas de la nutrición, metabolismo de lípidos, proteínas, lipoproteínas, glicemia",
            disciplinas = listOf("B"),
            iconEmoji = "\uD83E\uDDEA" // test tube
        ),
        Module(
            id = 4,
            nombre = "Sistema Endócrino",
            descripcion = "Mecanismos hormonales, eje hipotálamo-hipofisario, tiroides, suprarrenal, insulina/glucagón",
            disciplinas = listOf("H", "F", "B"),
            iconEmoji = "\u2696\uFE0F" // balance
        ),
        Module(
            id = 5,
            nombre = "Sistema Renal",
            descripcion = "Filtración glomerular, túbulo proximal, asa de Henle, equilibrio ácido-base, fosfocálcico",
            disciplinas = listOf("H", "F"),
            iconEmoji = "\uD83E\uDEC0" // anatomical heart → kidney proxy
        ),
        Module(
            id = 6,
            nombre = "Sistema Reproductor",
            descripcion = "Aparato reproductor femenino y masculino, ciclo sexual, embarazo, parto, lactancia",
            disciplinas = listOf("H", "F"),
            iconEmoji = "\uD83D\uDC76" // baby
        )
    )

    fun getModule(id: Int): Module? = modules.find { it.id == id }
}
