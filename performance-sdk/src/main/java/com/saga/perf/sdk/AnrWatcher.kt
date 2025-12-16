package com.saga.perf.sdk

import android.os.Handler
import android.os.HandlerThread
import android.os.Looper
import android.util.Log

object AnrWatcher {
    private val mainHandler = Handler(Looper.getMainLooper())
    private lateinit var bgHandler: Handler
    private var reported = false

    fun start() {
        val handlerThread = HandlerThread("PerfSDK-AnrWatcher")
        handlerThread.start()
        bgHandler = Handler(handlerThread.looper)
        bgHandler.post(::check)
    }

    private fun check() {
        var responded = false
        mainHandler.post { responded = true }

        bgHandler.postDelayed({
            if (!responded && !reported) {
                Log.e("PerfSDK", "监测到 ANR")
                reported = true
            } else if (responded && reported) {
                Log.d("PerfSDK", "从 ANR 状态恢复")
                reported = false
            }
            bgHandler.postDelayed(::check, 1000)
        }, 500)
    }
}