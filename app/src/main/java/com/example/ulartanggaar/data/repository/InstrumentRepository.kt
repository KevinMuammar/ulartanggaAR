package com.example.ulartanggaar.data.repository

import com.example.ulartanggaar.data.local.LocalInstrumentDataSource
import com.example.ulartanggaar.data.model.MusicInstrument

class InstrumentRepository {
    private val instruments = LocalInstrumentDataSource.instruments()

    fun getInstruments(): List<MusicInstrument> = instruments

    fun findByMarkerName(markerName: String): MusicInstrument? {
        return instruments.firstOrNull { it.markerName == markerName }
    }
}
