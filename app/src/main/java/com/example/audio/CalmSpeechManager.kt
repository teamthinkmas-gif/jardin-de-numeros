package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

/**
 * Calm, paused voice-over manager using Android's native TextToSpeech.
 * Fails silently if TTS is unavailable on the device.
 */
class CalmSpeechManager(context: Context) {
  private var tts: TextToSpeech? = null
  private var isReady = false
  @Volatile private var muted = false

  init {
    try {
      tts = TextToSpeech(context.applicationContext) { status ->
        if (status == TextToSpeech.SUCCESS) {
          val engine = tts ?: return@TextToSpeech
          val spanishLocale = Locale("es", "ES")
          val result = engine.setLanguage(spanishLocale)
          if (result == TextToSpeech.LANG_MISSING_DATA ||
            result == TextToSpeech.LANG_NOT_SUPPORTED
          ) {
            engine.setLanguage(Locale("es"))
          }
          // Calm, unhurried pace suitable for 8-9 year old neurodivergent learners
          engine.setSpeechRate(0.84f)
          engine.setPitch(1.0f)
          isReady = true
        } else {
          isReady = false
        }
      }
    } catch (_: Throwable) {
      isReady = false
      tts = null
    }
  }

  fun setMuted(isMuted: Boolean) {
    muted = isMuted
    if (isMuted) {
      stop()
    }
  }

  fun speak(text: String, forceEvenIfMuted: Boolean = false) {
    if ((!forceEvenIfMuted && muted) || !isReady || text.isBlank()) return
    try {
      tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "jardin_tts_${System.nanoTime()}")
    } catch (_: Throwable) {
      // Silent fallback if TTS throws
    }
  }

  fun stop() {
    try {
      tts?.stop()
    } catch (_: Throwable) {
      // Silent fallback
    }
  }

  fun release() {
    try {
      tts?.stop()
      tts?.shutdown()
    } catch (_: Throwable) {
      // Silent fallback
    } finally {
      tts = null
      isReady = false
    }
  }
}
