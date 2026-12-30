
package com.laziq.guard

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class EdgeActivity : Activity() {

    private lateinit var layout: LinearLayout
    private lateinit var challengeText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 30, 28, 30)
            setBackgroundColor(Color.rgb(13, 9, 21))
        }

        val title = TextView(this).apply {
            text = "YOU'VE GOT THIS"
            textSize = 25f
            setTextColor(Color.rgb(190, 145, 255))
            gravity = Gravity.CENTER
        }

        challengeText = TextView(this).apply {
            textSize = 23f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(10, 35, 10, 35)
        }

        layout.addView(title)
        layout.addView(challengeText)

        addButton("I COMPLETED IT — I'M GOOD") {
            Store.completedMission(this)
            Store.escapedUrge(this)
            showMessage("Proud of you. Keep going!")
        }

        addButton("I COMPLETED IT — STILL IN AN EDGE") {
            Store.completedMission(this)
            newChallenge()
        }

        addButton("GIVE ME ANOTHER MISSION") {
            newChallenge()
        }

        addButton("CLOSE") {
            finish()
        }

        setContentView(layout)
        newChallenge()
    }

    private fun addButton(label: String, action: () -> Unit) {
        val button = Button(this).apply {
            text = label
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(115, 55, 200))
            setOnClickListener { action() }
        }

        layout.addView(button)
    }

    private fun newChallenge() {
        challengeText.text = Challenge.next()
    }

    private fun showMessage(message: String) {
        challengeText.text = message

        layout.removeViews(2, layout.childCount - 2)

        addButton("BACK TO HOME") {
            finish()
        }
    }
}
