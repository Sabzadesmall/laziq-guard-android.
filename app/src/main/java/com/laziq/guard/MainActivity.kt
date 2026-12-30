
package com.laziq.guard

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private val purple = Color.rgb(155, 104, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(13, 9, 21)
        window.navigationBarColor = Color.rgb(13, 9, 21)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 30, 28, 30)
            setBackgroundColor(Color.rgb(13, 9, 21))
        }

        fun text(value: String, size: Float, color: Int): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                setPadding(8, 12, 8, 12)
            }
        }

        val title = text("LAZIQ GUARD", 25f, purple)
        val days = text("DAY ${Store.getDays(this)}", 42f, Color.WHITE)
        val stats = text(
            "Urges overcome: ${Store.getEscapes(this)}\nMissions completed: ${Store.getMissions(this)}",
            16f,
            Color.LTGRAY
        )

        val start = Button(this).apply {
            this.text = "ENABLE FLOATING COUNTER"
            setTextColor(Color.WHITE)
            setBackgroundColor(purple)
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                } else {
                    startService(
                        Intent(this@MainActivity, FloatingService::class.java)
                    )
                }
            }
        }

        layout.addView(title)
        layout.addView(days)
        layout.addView(stats)
        layout.addView(start)

        setContentView(layout)
    }
}
