package com.example.ledgersync

import android.app.Activity
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import com.example.channel.IEndpoint

class MainActivity : Activity() {

    private val targetPackage = "com.example.stocksync"
    private val action = "com.example.channel.BIND"

    private var status: TextView? = null

    private val connection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            Core.peer = IEndpoint.Stub.asInterface(service)
            status?.text = "ready"
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            Core.peer = null
            status?.text = "disconnected"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(48, 96, 48, 48)
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

        val title = TextView(this).apply {
            text = "Ledger"
            textSize = 28f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 32)
        }

        status = TextView(this).apply {
            text = "connecting"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 48)
        }

        val runButton = Button(this).apply {
            text = "동기화 시작"
            setOnClickListener {
                status?.text = "running"
                Core.peer?.start()
                Core.begin()
            }
        }

        root.addView(title)
        root.addView(status)
        root.addView(runButton)
        setContentView(root)

        val local = Intent(this, EndpointService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(local)
        } else {
            startService(local)
        }

        val intent = Intent(action).setPackage(targetPackage)
        bindService(intent, connection, Context.BIND_AUTO_CREATE)
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            unbindService(connection)
        } catch (_: Exception) {
        }
    }
}
