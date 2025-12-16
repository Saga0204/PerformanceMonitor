package com.saga.perf.sdk

import android.content.Context

object PerformanceMonitor {
    private var initialized = false

    @Synchronized
    fun init(context: Context) {
        if (initialized) return
        initialized = true

        FrameMonitor.start()
        AnrWatcher.start()
        AnrSignalWatcher.start()
    }
}