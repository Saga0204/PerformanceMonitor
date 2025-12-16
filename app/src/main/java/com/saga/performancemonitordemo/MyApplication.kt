package com.saga.performancemonitordemo

import android.app.Application
import com.saga.perf.sdk.PerformanceMonitor

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        PerformanceMonitor.init(this)
    }
}