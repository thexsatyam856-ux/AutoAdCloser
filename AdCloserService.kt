package com.example.autoadcloser

import android.accessibilityservice.AccessibilityService
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import java.util.Locale

class AdCloserService : AccessibilityService() {
    private val handler = Handler(Looper.getMainLooper())
    private var scanRunning = false

    private val scanTask = object : Runnable {
        override fun run() {
            if (!scanRunning) return
            try {
                rootInActiveWindow?.let { root ->
                    val target = findCloseButton(root)
                    if (target != null) {
                        target.performAction(AccessibilityNodeInfo.ACTION_CLICK)
                    }
                    root.recycle()
                }
            } catch (_: Exception) {
                // Some apps block accessibility tree inspection; fail safely.
            }
            handler.postDelayed(this, 900)
        }
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        scanRunning = true
        handler.post(scanTask)
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // The periodic scan also handles layered close prompts that appear after a tap.
    }

    override fun onInterrupt() {
        scanRunning = false
        handler.removeCallbacks(scanTask)
    }

    override fun onDestroy() {
        scanRunning = false
        handler.removeCallbacks(scanTask)
        super.onDestroy()
    }

    private fun findCloseButton(node: AccessibilityNodeInfo): AccessibilityNodeInfo? {
        val text = (node.text?.toString() ?: "").trim().lowercase(Locale.ROOT)
        val desc = (node.contentDescription?.toString() ?: "").trim().lowercase(Locale.ROOT)
        val viewId = (node.viewIdResourceName ?: "").lowercase(Locale.ROOT)
        val combined = "$text $desc $viewId"

        // Only use explicit close/skip/dismiss labels; avoid tapping arbitrary "X".
        val labels = listOf("close ad", "close", "skip ad", "skip", "dismiss", "not now")
        val looksLikeClose = labels.any { combined.contains(it) }

        if (looksLikeClose && node.isVisibleToUser && node.isEnabled) {
            if (node.isClickable) return node
            var parent = node.parent
            var depth = 0
            while (parent != null && depth < 4) {
                if (parent.isClickable && parent.isVisibleToUser && parent.isEnabled) return parent
                val next = parent.parent
                parent.recycle()
                parent = next
                depth++
            }
        }

        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            val result = findCloseButton(child)
            child.recycle()
            if (result != null) return result
        }
        return null
    }
}
