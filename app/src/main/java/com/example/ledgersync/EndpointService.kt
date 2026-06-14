package com.example.ledgersync

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import com.example.channel.IEndpoint

class EndpointService : Service() {

    private val binder = object : IEndpoint.Stub() {
        override fun start() {
            Core.begin()
        }

        override fun exchange() {
            Core.exchange()
        }
    }

    override fun onCreate() {
        super.onCreate()
        val channelId = "ledger.session"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Ledger",
                NotificationManager.IMPORTANCE_LOW
            )
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
        val notification: Notification =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                Notification.Builder(this, channelId)
                    .setContentTitle("Ledger")
                    .setContentText("동기화 준비됨")
                    .setSmallIcon(android.R.drawable.stat_notify_sync)
                    .build()
            } else {
                @Suppress("DEPRECATION")
                Notification.Builder(this)
                    .setContentTitle("Ledger")
                    .setContentText("동기화 준비됨")
                    .setSmallIcon(android.R.drawable.stat_notify_sync)
                    .build()
            }
        startForeground(1, notification)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder = binder
}
