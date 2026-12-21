package com.zhenya.myassistant

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class ScreenReaderService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null || event.packageName == null) return
        val sb = StringBuilder()
        event.text?.forEach { if (!it.isNullOrBlank()) sb.append(it).append('\n') }
        event.source?.let { collect(it, sb) }
        if (sb.isNotEmpty()) {
            lastText = "Приложение: " + event.packageName + "\n" + sb.toString()
        }
    }

    private fun collect(node: AccessibilityNodeInfo?, sb: StringBuilder) {
        if (node == null) return
        node.text?.let { if (it.isNotBlank()) sb.append(it).append('\n') }
        node.contentDescription?.let { if (it.isNotBlank()) sb.append(it).append('\n') }
        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            collect(child, sb)
            try { child.recycle() } catch (_: Exception) {}
        }
    }

    override fun onInterrupt() {}

    companion object {
        @JvmStatic
        var lastText: String = ""
    }
}
