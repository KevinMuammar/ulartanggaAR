package com.example.ulartanggaar.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import android.util.Log

class InstrumentSoundPlayer(private val context: Context) {

    private val soundPool: SoundPool = SoundPool.Builder()
        .setMaxStreams(2)
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                .build()
        )
        .build()

    private val loadedSounds = mutableMapOf<Int, Int>()
    private val loadingQueued = mutableSetOf<Int>()

    init {
        soundPool.setOnLoadCompleteListener { _, sampleId, status ->
            Log.d("SoundPlayer", "Loaded soundId=$sampleId status=$status")
            val rawId = loadedSounds.entries.find { it.value == sampleId }?.key
            if (rawId != null) loadingQueued.remove(rawId)
            if (status == 0) {
                soundPool.play(sampleId, 1.0f, 1.0f, 1, 0, 1.0f)
            }
        }
    }

    fun play(rawResId: Int) {
        val existing = loadedSounds[rawResId]
        if (existing != null) {
            soundPool.play(existing, 1.0f, 1.0f, 1, 0, 1.0f)
        } else if (rawResId !in loadingQueued) {
            loadingQueued.add(rawResId)
            val soundId = soundPool.load(context, rawResId, 1)
            Log.d("SoundPlayer", "load rawResId=$rawResId -> soundId=$soundId")
            if (soundId != 0) {
                loadedSounds[rawResId] = soundId
            }
        }
    }

    fun release() {
        soundPool.release()
        loadedSounds.clear()
        loadingQueued.clear()
    }
}
