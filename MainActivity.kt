package com.cart3r.gillamenu

import android.app.Activity
import android.os.Bundle
import android.view.InputDevice
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.Gravity
import android.graphics.Color
import android.graphics.Typeface
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Switch
import android.widget.ScrollView

class MainActivity : Activity() {
    private lateinit var root: LinearLayout
    private lateinit var status: TextView
    private var menuVisible = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.setBackgroundColor(Color.rgb(12, 12, 16))
        buildMenu()
    }

    private fun buildMenu() {
        val scroll = ScrollView(this)
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 22, 28, 22)
            setBackgroundColor(Color.rgb(12, 12, 16))
        }
        scroll.addView(root)

        val title = TextView(this).apply {
            text = "CART3R GILLA MENU"
            textSize = 27f
            setTextColor(Color.rgb(255, 55, 65))
            typeface = Typeface.DEFAULT_BOLD
        }
        root.addView(title)
        val subtitle = TextView(this).apply {
            text = "STANDALONE DEMO • QUEST CONTROLLER INPUT"
            textSize = 12f
            setTextColor(Color.LTGRAY)
        }
        root.addView(subtitle)

        status = TextView(this).apply {
            text = "Status: Demo ready"
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(0, 18, 0, 14)
        }
        root.addView(status)

        section("PLAYER OPTIONS")
        addToggle("Long Arms")
        addToggle("Speed Boost")
        addToggle("Pull Mod")

        section("MONSTER SELECTOR")
        addToggle("Webster selected")
        addInfo("Webster: wall-walking, grab arms and a 10-second web-trap concept.")

        section("WEBSTER OPTIONS")
        addToggle("Wall Walking")
        addToggle("Web Trap")
        addToggle("Grab Arms")
        addInfo("Y: web action concept  •  Grab buttons: arm action concept  •  B: interaction concept")

        section("CONTROLS")
        addInfo("Right Trigger: select / activate focused option")
        addInfo("X: show or hide this menu (when the app has controller focus)")
        addInfo("This is a standalone interface demo. It does not connect to or modify GILLA VR.")

        setContentView(scroll)
    }

    private fun section(label: String) {
        root.addView(TextView(this).apply {
            text = label
            textSize = 17f
            setTextColor(Color.rgb(255, 75, 80))
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, 22, 0, 8)
        })
    }

    private fun addToggle(label: String) {
        root.addView(Switch(this).apply {
            text = label
            textSize = 16f
            setTextColor(Color.WHITE)
            buttonTintList = null
            setPadding(0, 6, 0, 6)
        })
    }

    private fun addInfo(label: String) {
        root.addView(TextView(this).apply {
            text = label
            textSize = 13f
            setTextColor(Color.LTGRAY)
            setPadding(0, 4, 0, 8)
        })
    }

    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN && event.keyCode == KeyEvent.KEYCODE_X) {
            menuVisible = !menuVisible
            status.text = if (menuVisible) "Status: Menu visible" else "Status: Menu hidden (press X)"
            root.visibility = if (menuVisible) android.view.View.VISIBLE else android.view.View.INVISIBLE
            return true
        }
        return super.dispatchKeyEvent(event)
    }

    override fun dispatchGenericMotionEvent(event: MotionEvent): Boolean {
        if (event.isFromSource(InputDevice.SOURCE_JOYSTICK) ||
            event.isFromSource(InputDevice.SOURCE_GAMEPAD)) {
            val trigger = event.getAxisValue(MotionEvent.AXIS_RTRIGGER)
            if (trigger > 0.8f) status.text = "Status: Right Trigger detected"
        }
        return super.dispatchGenericMotionEvent(event)
    }
}
