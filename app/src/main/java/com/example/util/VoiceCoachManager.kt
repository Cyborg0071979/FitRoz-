package com.example.util

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

class VoiceCoachManager(private val context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var isInitialized = false
    private var enabled = true

    init {
        try {
            tts = TextToSpeech(context.applicationContext, this)
        } catch (e: Exception) {
            Log.e("VoiceCoachManager", "Failed to initialize TTS", e)
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("hi", "IN"))
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                // Fallback to English
                tts?.setLanguage(Locale.US)
                Log.d("VoiceCoachManager", "Hindi voice data missing, using standard English voice.")
            }
            isInitialized = true
        } else {
            Log.e("VoiceCoachManager", "TTS Initialization failed.")
        }
    }

    fun setEnabled(isEnabled: Boolean) {
        this.enabled = isEnabled
    }

    fun speak(text: String, languageCode: String) {
        if (!enabled || !isInitialized || tts == null) return

        try {
            if (languageCode == "hi") {
                val hiLocale = Locale("hi", "IN")
                val avail = tts?.isLanguageAvailable(hiLocale)
                if (avail != TextToSpeech.LANG_MISSING_DATA && avail != TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts?.setLanguage(hiLocale)
                } else {
                    tts?.setLanguage(Locale.US)
                }
            } else {
                // English or Hinglish is pronounced using the United States accent/phonetics
                tts?.setLanguage(Locale.US)
            }
            
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "FitRozCoach")
        } catch (e: Exception) {
            Log.e("VoiceCoachManager", "Error calling TTS peak", e)
        }
    }

    fun stop() {
        if (isInitialized) {
            tts?.stop()
        }
    }

    fun shutdown() {
        try {
            tts?.stop()
            tts?.shutdown()
            tts = null
            isInitialized = false
        } catch (e: Exception) {
            Log.e("VoiceCoachManager", "Error shutting down TextToSpeech", e)
        }
    }
}
