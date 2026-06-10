package com.example.ulartanggaar.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool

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

    fun play(rawResId: Int) {
        val soundId = loadedSounds.getOrPut(rawResId) {
            soundPool.load(context, rawResId, 1)
        }
        soundPool.play(soundId, 1.0f, 1.0f, 1, 0, 1.0f)
    }

    fun release() {
        soundPool.release()
        loadedSounds.clear()
    }
}
