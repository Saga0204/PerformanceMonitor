package com.saga.perf.sdk

import android.os.Looper
import android.util.Log
import android.util.Printer
import java.lang.reflect.Field

object AnrSignalWatcher {
    private var dispatchTime: Long = 0

    fun start() {
        try {
            val field = Looper::class.java.getDeclaredField("mLogging")
            field.isAccessible = true
            field.set(Looper.getMainLooper(), Printer { x ->
                if (x == null) {
                    Log.e("PerfSDK", "ANR : 监测到 null")
                    return@Printer
                }
                if (x.startsWith(">>>>> Dispatching to")) {
                    dispatchTime = System.currentTimeMillis()
                } else if (x.startsWith("<<<<< Finished to")) {
                    val cost = System.currentTimeMillis() - dispatchTime
                    if (cost > 5000) {
                        Log.e("PerfSDK", "慢消息: ${cost}ms (可能触发 ANR)")
                    }
                }
            })
        } catch (e: Exception) {
             Log.e("PerfSDK", "Hook 失败", e)
        }
    }
}