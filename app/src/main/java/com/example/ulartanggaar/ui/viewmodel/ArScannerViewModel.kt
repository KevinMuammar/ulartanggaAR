package com.example.ulartanggaar.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.ulartanggaar.data.model.MusicInstrument
import com.example.ulartanggaar.data.repository.InstrumentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

class ArScannerViewModel(
    private val repository: InstrumentRepository = InstrumentRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(
        ArScannerUiState(instruments = repository.getInstruments())
    )
    val uiState: StateFlow<ArScannerUiState> = _uiState.asStateFlow()

    fun onMarkerDetected(markerName: String) {
        _uiState.update { current ->
            val currentName = current.currentInstrument?.markerName

            if (currentName == markerName) {
                if (current.trackingStatus == "${current.currentInstrument?.name} terdeteksi.") return@update current
                return@update current.copy(trackingStatus = "${current.currentInstrument?.name} terdeteksi.")
            }

            if (current.locked) return@update current

            val instrument = repository.findByMarkerName(markerName)
            if (instrument == null) {
                return@update current.copy(trackingStatus = "Marker '$markerName' tidak terdaftar.")
            }

            current.copy(
                currentInstrument = instrument,
                currentQuestion = instrument.randomQuestion(),
                selectedAnswer = null,
                isAnswerCorrect = null,
                trackingStatus = "${instrument.name} terdeteksi.",
                locked = true
            )
        }
    }

    fun onMarkerLost(markerName: String) {
        if (_uiState.value.currentInstrument?.markerName == markerName) {
            _uiState.update { current ->
                val newStatus = "Marker hilang. Arahkan kembali ke gambar."
                if (current.trackingStatus == newStatus) return@update current
                current.copy(trackingStatus = newStatus)
            }
        }
    }

    fun resetScanner() {
        _uiState.update {
            ArScannerUiState(instruments = it.instruments)
        }
    }

    fun answer(option: String) {
        val question = _uiState.value.currentQuestion ?: return
        _uiState.update {
            it.copy(
                selectedAnswer = option,
                isAnswerCorrect = option == question.correctAnswer
            )
        }
    }

    fun dismissOnboarding() {
        _uiState.update { it.copy(showOnboarding = false) }
    }

    private fun MusicInstrument.randomQuestion() = questions[Random.nextInt(questions.size)]
}
