package com.saga.performancemonitordemo

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import com.saga.perf.sdk.FrameMonitor

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btn_anr).setOnClickListener {
            Thread.sleep(8000)
        }

        findViewById<Button>(R.id.btn_show_fps).setOnClickListener {
            val fps = FrameMonitor.getFps()
            Log.d("PerfSDK", "当前帧率：$fps")
        }
    }
}