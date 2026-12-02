package com.example.a11y

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    companion object {
        var logTextView: TextView? = null
        val logsBuffer = StringBuilder("Captured Events:\n\n")
        fun appendLog(entry: String) {
            logsBuffer.insert(18, "$entry\n--------------------\n")
            logTextView?.post { logTextView?.text = logsBuffer.toString() }
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }
        val btnSettings = Button(this).apply {
            text = "1. Open Accessibility Settings"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        val btnClear = Button(this).apply {
            text = "Clear Logs"
            setOnClickListener {
                logsBuffer.clear().append("Captured Events:\n\n")
                logTextView?.text = logsBuffer.toString()
            }
        }
        val tvLogs = TextView(this).apply {
            text = logsBuffer.toString()
            textSize = 14f
            setPadding(0, 24, 0, 0)
        }
        logTextView = tvLogs
        rootLayout.addView(btnSettings)
        rootLayout.addView(btnClear)
        rootLayout.addView(ScrollView(this).apply { addView(tvLogs) })
        setContentView(rootLayout)
    }
}
