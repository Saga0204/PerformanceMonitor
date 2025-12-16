package com.saga.perf.sdk

import android.view.Choreographer
import com.saga.perf.sdk.utils.LogUtil

object FrameMonitor : Choreographer.FrameCallback {
    private var lastFrameTimeNanos = 0L
    private val frameTimes = ArrayList<Long>()
    private const val MAX_FRAME_COUNT = 60
    private const val DROP_FRAME_THRESHOLD_NANOS = 33_333_333L

    fun start() {
        Choreographer.getInstance().postFrameCallback(this)
        LogUtil.d("帧数监测已启动")
    }

    override fun doFrame(frameTimeNanos: Long) {
        if (lastFrameTimeNanos != 0L) {
            val diff = frameTimeNanos - lastFrameTimeNanos
            val ms = diff / 1_000_000L

            frameTimes.add(diff)

            if (frameTimes.size > MAX_FRAME_COUNT) {
                frameTimes.removeAt(0)
            }

            if (diff > DROP_FRAME_THRESHOLD_NANOS) {
                LogUtil.w("监测到掉帧 持续时间: ${ms}ms")
            }
        }
        lastFrameTimeNanos = frameTimeNanos
        Choreographer.getInstance().postFrameCallback(this)
    }

    fun getFps(): Float {
        if (frameTimes.isEmpty()) return 0f
        val totalDuration = frameTimes.sum()
        val avgIntervalMs = totalDuration.toDouble() / frameTimes.size / 1_000_000.0
        return (1000f / avgIntervalMs).toFloat()
    }

    fun getFrameCount(): Int = frameTimes.size
}