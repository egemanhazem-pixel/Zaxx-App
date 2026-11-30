package com.example.audio

import android.content.Context
import android.media.MediaPlayer
import android.util.Log
import com.example.R

private const val TAG = "BackgroundMusic"

class BackgroundMusicController(private val context: Context) {

    private var mediaPlayer: MediaPlayer? = null
    private var isEnabled: Boolean = true
    private var isForeground: Boolean = true

    fun startIfNeeded() {
        if (!isEnabled || !isForeground) return
        try {
            if (mediaPlayer == null) {
                mediaPlayer = MediaPlayer.create(context.applicationContext, R.raw.zaxx_ambient_loop)?.apply {
                    isLooping = true
                    setVolume(0.36f, 0.36f)
                }
            }
            mediaPlayer?.let { player ->
                if (!player.isPlaying) {
                    player.start()
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Unable to start ambient background music", e)
        }
    }

    fun setMusicEnabled(enabled: Boolean) {
        isEnabled = enabled
        if (enabled) {
            startIfNeeded()
        } else {
            pauseInternal()
        }
    }

    fun onForeground() {
        isForeground = true
        if (isEnabled) {
            startIfNeeded()
        }
    }

    fun onBackground() {
        isForeground = false
        pauseInternal()
    }

    private fun pauseInternal() {
        try {
            mediaPlayer?.let { player ->
                if (player.isPlaying) {
                    player.pause()
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Unable to pause ambient background music", e)
        }
    }

    fun release() {
        try {
            mediaPlayer?.release()
        } catch (e: Exception) {
            Log.e(TAG, "Unable to release MediaPlayer", e)
        } finally {
            mediaPlayer = null
        }
    }
}
