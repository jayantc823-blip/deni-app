package com.example.a11y

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ResearchAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        event ?: return
        val pkg = event.packageName?.toString() ?: "Unknown"
        if (pkg == packageName) return
        when (event.eventType) {
            AccessibilityEvent.TYPE_VIEW_CLICKED,
            AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED -> {
                val typeName = if (event.eventType == AccessibilityEvent.TYPE_VIEW_CLICKED) "CLICK" else "TEXT"
                val eventText = event.text.joinToString(" ")
                val nodeTexts = mutableListOf<String>()
                extractText(event.source, nodeTexts)
                val time = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
                val summary = "[$time] $typeName | App: $pkg\nEventText: $eventText\nNodeText: $nodeTexts"
                MainActivity.appendLog(summary)
            }
        }
    }
    private fun extractText(node: AccessibilityNodeInfo?, list: MutableList<String>) {
        if (node == null) return
        node.text?.toString()?.takeIf { it.isNotBlank() }?.let { list.add(it) }
        node.contentDescription?.toString()?.takeIf { it.isNotBlank() }?.let { list.add("Desc:$it") }
        for (i in 0 until node.childCount) {
            extractText(node.getChild(i), list)
        }
    }
    override fun onInterrupt() {}
}
