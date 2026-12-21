
package com.magicsmart.tapper3

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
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
            setPadding(30, 30, 30, 30)
            setBackgroundColor(Color.rgb(15, 20, 40))
        }

        val title = TextView(this).apply {
            text = "MAGIC SMART TAPPER 3.0"
            textSize = 24f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        val info = TextView(this).apply {
            text = "\nMagic Tiles 3\n\nScreen analysis prototype\nAutomatic tapping is not implemented yet."
            textSize = 17f
            gravity = Gravity.CENTER
            setTextColor(Color.LTGRAY)
        }

        val button = Button(this).apply {
            text = "START SCREEN ANALYSIS"
            setOnClickListener {
                info.text = "Screen analysis permission and recognition are not connected in this screen yet."
            }
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(button)
        setContentView(layout)
    }
}
