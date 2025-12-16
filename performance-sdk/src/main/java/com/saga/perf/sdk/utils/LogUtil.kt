package com.saga.perf.sdk.utils

import android.util.Log

object LogUtil {
    private const val TAG = "PerfSDK"
    fun d(msg: String) = Log.d(TAG, msg)
    fun w(msg: String) = Log.w(TAG, msg)
    fun e(msg: String) = Log.e(TAG, msg)
}