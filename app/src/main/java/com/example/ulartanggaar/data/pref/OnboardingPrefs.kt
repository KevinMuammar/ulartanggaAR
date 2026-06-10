package com.example.ulartanggaar.data.pref

import android.content.Context
import android.content.SharedPreferences

class OnboardingPrefs(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("onboarding_prefs", Context.MODE_PRIVATE)

    fun isOnboardingFinished(): Boolean {
        return prefs.getBoolean("is_finished", false)
    }

    fun setOnboardingFinished(finished: Boolean) {
        prefs.edit().putBoolean("is_finished", finished).apply()
    }
}
