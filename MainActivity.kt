
package com.clashaicoach

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(32, 40, 32, 40)
        layout.setBackgroundColor(Color.rgb(18, 25, 42))

        val title = TextView(this)
        title.text = "⚔️ CLASH AI COACH"
        title.textSize = 28f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Sənin şəxsi döyüş köməkçin"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER

        val status = TextView(this)
        status.text = "Sistem hazırdır"
        status.textSize = 20f
        status.setTextColor(Color.GREEN)
        status.gravity = Gravity.CENTER

        val startButton = Button(this)
        startButton.text = "DÖYÜŞ ANALİZİNƏ BAŞLA"

        startButton.setOnClickListener {
            status.text = "Ekran analizi növbəti mərhələdə əlavə ediləcək"
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)

        layout.addView(startButton)

        setContentView(layout)
    }
}
