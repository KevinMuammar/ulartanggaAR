package com.example.ulartanggaar.ui.viewmodel

import com.example.ulartanggaar.data.model.MusicInstrument
import com.example.ulartanggaar.data.model.QuizQuestion

data class ArScannerUiState(
    val instruments: List<MusicInstrument> = emptyList(),
    val currentInstrument: MusicInstrument? = null,
    val currentQuestion: QuizQuestion? = null,
    val selectedAnswer: String? = null,
    val isAnswerCorrect: Boolean? = null,
    val trackingStatus: String = "Arahkan kamera ke gambar alat musik pada papan fisik.",
    val locked: Boolean = false,
    val showOnboarding: Boolean = true
)
