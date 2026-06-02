package com.example.morse

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlin.math.sin

object MorseAudioPlayer {

    /**
     * Plays a single sine wave beep using dynamic short-buffer creation.
     * This runs inside Dispatchers.IO and blocking is confined to the specific sound thread.
     */
    suspend fun playTone(durationMs: Int, frequencyHz: Int) = withContext(Dispatchers.IO) {
        if (durationMs <= 0) return@withContext
        val sampleRate = 44100
        val numSamples = (durationMs * sampleRate) / 1000
        val generatedSnd = ShortArray(numSamples)

        // Generate clean sine wave
        for (i in 0 until numSamples) {
            val angle = 2.0 * Math.PI * i / (sampleRate.toDouble() / frequencyHz)
            generatedSnd[i] = (sin(angle) * Short.MAX_VALUE).toInt().toShort()
        }

        var audioTrack: AudioTrack? = null
        try {
            audioTrack = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(numSamples * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            audioTrack.write(generatedSnd, 0, numSamples)
            audioTrack.play()

            // Await static track completion
            delay(durationMs.toLong())
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            try {
                audioTrack?.stop()
                audioTrack?.release()
            } catch (e: Exception) {
                // Ignore release errors
            }
        }
    }

    /**
     * Translates and plays a Morse Code string formatted in standard spaced form (e.g. ".- / -...").
     * Calls callbacks during active beeps to synchronize animations.
     */
    suspend fun playMorseString(
        morse: String,
        wpm: Int,
        frequencyHz: Int,
        onActiveBeepState: (isActive: Boolean) -> Unit = {}
    ) {
        val dotDurationMs = 1200 / wpm
        val dashDurationMs = dotDurationMs * 3
        val elementSpaceMs = dotDurationMs
        val letterSpaceMs = (dotDurationMs * 3) - elementSpaceMs // 2 units extra
        val wordSpaceMs = (dotDurationMs * 7) - elementSpaceMs   // 6 units extra

        // Morse sequences usually contain spacing slashes for space or spaces between letters
        val elements = morse.trim().split(" ")
        for (token in elements) {
            if (token == "/") {
                delay(wordSpaceMs.toLong())
                continue
            }

            for (symbol in token) {
                val duration = when (symbol) {
                    '.' -> dotDurationMs
                    '-' -> dashDurationMs
                    else -> 0
                }
                
                if (duration > 0) {
                    onActiveBeepState(true)
                    playTone(duration, frequencyHz)
                    onActiveBeepState(false)
                    delay(elementSpaceMs.toLong())
                }
            }
            delay(letterSpaceMs.toLong())
        }
    }
}
