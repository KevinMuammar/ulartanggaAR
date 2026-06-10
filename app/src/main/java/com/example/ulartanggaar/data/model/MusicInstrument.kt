package com.example.ulartanggaar.data.model

data class MusicInstrument(
    val id: String,
    val name: String,
    val origin: String,
    val description: String,
    val markerName: String,
    val markerAssetPath: String,
    val markerPhysicalWidthMeters: Float,
    val modelAssetPath: String,
    val soundRawResId: Int? = null,
    val questions: List<QuizQuestion>
)
