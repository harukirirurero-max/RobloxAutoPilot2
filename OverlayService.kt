package jp.example.robloxautopilot

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class OverlayService : Service() {
    private lateinit var wm: WindowManager
    private var panel: View? = null
    private var enabled = false

    override fun onCreate() {
        super.onCreate()
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 10, 12, 10)
            setBackgroundColor(Color.rgb(30, 35, 45))
        }
        val title = TextView(this).apply {
            text = "🎮 AUTO PILOT"
            setTextColor(Color.WHITE)
            textSize = 14f
            gravity = Gravity.CENTER
        }
        val status = TextView(this).apply {
            text = "状態：停止中"
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        val toggle = Button(this).apply {
            text = "▶ ON"
            setOnClickListener {
                enabled = !enabled
                text = if (enabled) "⏸ OFF" else "▶ ON"
                status.text = if (enabled) "状態：ON（試作表示）" else "状態：停止中"
            }
        }
        val close = Button(this).apply {
            text = "✕ 閉じる"
            setOnClickListener { stopSelf() }
        }
        layout.addView(title); layout.addView(status); layout.addView(toggle); layout.addView(close)

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.TOP or Gravity.END; x = 16; y = 70 }

        layout.setOnTouchListener(object : View.OnTouchListener {
            var downX = 0f; var downY = 0f
            var startX = 0; var startY = 0
            override fun onTouch(v: View, e: MotionEvent): Boolean {
                when (e.action) {
                    MotionEvent.ACTION_DOWN -> {
                        downX = e.rawX; downY = e.rawY
                        startX = params.x; startY = params.y
                        return true
                    }
                    MotionEvent.ACTION_MOVE -> {
                        params.x = (startX + downX - e.rawX).toInt()
                        params.y = (startY + e.rawY - downY).toInt()
                        wm.updateViewLayout(layout, params)
                        return true
                    }
                }
                return false
            }
        })
        panel = layout
        wm.addView(layout, params)
    }

    override fun onDestroy() {
        panel?.let { wm.removeView(it) }
        panel = null
        super.onDestroy()
    }
    override fun onBind(intent: Intent?): IBinder? = null
}
