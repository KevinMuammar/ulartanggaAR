package com.example.ulartanggaar.ar

import android.content.Context
import android.graphics.BitmapFactory
import android.util.Log
import com.example.ulartanggaar.data.model.MusicInstrument
import com.google.ar.core.AugmentedImageDatabase
import com.google.ar.core.Session

object AugmentedImageDatabaseFactory {
    private const val TAG = "AR_DB_FACTORY"

    fun create(
        context: Context,
        session: Session,
        instruments: List<MusicInstrument>
    ): AugmentedImageDatabase {
        val database = AugmentedImageDatabase(session)

        instruments.forEach { instrument ->
            try {
                context.assets.open(instrument.markerAssetPath).use { inputStream ->
                    val bitmap = BitmapFactory.decodeStream(inputStream)
                    if (bitmap != null) {
                        database.addImage(
                            instrument.markerName,
                            bitmap,
                            instrument.markerPhysicalWidthMeters
                        )
                        Log.d(TAG, "Added marker: ${instrument.markerName}")
                    } else {
                        Log.w(TAG, "Bitmap null for: ${instrument.markerName}")
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "Failed to load marker: ${instrument.markerName}", e)
            }
        }

        return database
    }
}
