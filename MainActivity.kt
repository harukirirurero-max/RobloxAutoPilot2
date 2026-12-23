package jp.example.robloxautopilot

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val requestOverlay = 410
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
        }
        box.addView(TextView(this).apply {
            text = "Roblox Auto Pilot\n\n右上に表示するON/OFFパネルの試作版です。"
            textSize = 20f
        })
        box.addView(Button(this).apply {
            text = "① オーバーレイ権限を許可"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    startActivityForResult(
                        Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                            Uri.parse("package:$packageName")), requestOverlay)
                } else startOverlay()
            }
        })
        box.addView(Button(this).apply {
            text = "② Robloxを起動"
            setOnClickListener {
                val launch = packageManager.getLaunchIntentForPackage("com.roblox.client")
                if (launch != null) startActivity(launch)
                else Toast.makeText(this@MainActivity, "Robloxが見つかりません", Toast.LENGTH_SHORT).show()
            }
        })
        box.addView(Button(this).apply {
            text = "③ 右上パネルを表示"
            setOnClickListener { startOverlay() }
        })
        setContentView(box)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == requestOverlay && Settings.canDrawOverlays(this)) startOverlay()
    }

    private fun startOverlay() {
        if (!Settings.canDrawOverlays(this)) {
            Toast.makeText(this, "先にオーバーレイ権限を許可してください", Toast.LENGTH_SHORT).show()
            return
        }
        startService(Intent(this, OverlayService::class.java))
        Toast.makeText(this, "右上パネルを表示しました", Toast.LENGTH_SHORT).show()
    }
}
