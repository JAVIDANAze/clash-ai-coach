
package com.clashaicoach

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    private val bgColor = Color.rgb(18, 25, 42)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun showHome() {
        val layout = createLayout()

        val title = createText("⚔️ CLASH AI COACH", 28f, Color.WHITE)
        val subtitle = createText(
            "Sənin şəxsi döyüş köməkçin",
            18f,
            Color.LTGRAY
        )

        val status = createText(
            "Analiz sistemi hazırdır",
            20f,
            Color.GREEN
        )

        val startButton = Button(this)
        startButton.text = "DÖYÜŞ ANALİZİNƏ BAŞLA"

        startButton.setOnClickListener {
            showAnalysis()
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(startButton)

        setContentView(layout)
    }

    private fun showAnalysis() {
        val layout = createLayout()

        val title = createText(
            "⚔️ DÖYÜŞ ANALİZİ",
            26f,
            Color.WHITE
        )

        val info = createText(
            "Analiz bölməsinə xoş gəlmisən!\n\n" +
            "Burada Clash Royale döyüşlərinin " +
            "təhlili aparılacaq.\n\n" +
            "Analiz modulu hazırlanır.",
            18f,
            Color.LTGRAY
        )

        val backButton = Button(this)
        backButton.text = "GERİ"

        backButton.setOnClickListener {
            showHome()
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(backButton)

        setContentView(layout)
    }

    private fun createLayout(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 40, 32, 40)
            setBackgroundColor(bgColor)
        }
    }

    private fun createText(
        value: String,
        size: Float,
        color: Int
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            setPadding(0, 16, 0, 16)
        }
    }
}

