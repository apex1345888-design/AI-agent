package com.zhenya.myassistant

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnEnable).setOnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }

        findViewById<Button>(R.id.btnRead).setOnClickListener {
            val text = ScreenReaderService.lastText
            findViewById<TextView>(R.id.tvStatus).text = if (text.isBlank()) {
                getString(R.string.status_empty)
            } else {
                text
            }
        }

        findViewById<Button>(R.id.btnShare).setOnClickListener {
            val text = ScreenReaderService.lastText
            if (text.isNotBlank()) {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, text)
                }
                startActivity(Intent.createChooser(intent, "Отправить текст экрана"))
            }
        }
    }
}
