package com.example.autoadcloser

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
        }
        val title = TextView(this).apply {
            text = "Auto Ad Closer\n\nThis prototype taps clearly labelled Close / Skip / Dismiss buttons."
            textSize = 20f
            gravity = Gravity.CENTER
        }
        val settingsButton = Button(this).apply {
            text = "Enable Accessibility Service"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        val note = TextView(this).apply {
            text = "\nAfter enabling Auto Ad Closer in Accessibility settings, return to an app with an ad. It will attempt to tap labelled close controls. Turn the service off here in Accessibility settings when not needed.\n\nLimitations: it cannot reliably recognize graphic-only X icons or every ad layout. It may miss buttons or click an unrelated clearly labelled Close control. Test cautiously."
            textSize = 15f
        }
        layout.addView(title)
        layout.addView(settingsButton)
        layout.addView(note)
        setContentView(layout)
    }
}
