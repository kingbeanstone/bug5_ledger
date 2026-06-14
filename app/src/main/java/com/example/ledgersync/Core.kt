package com.example.ledgersync

import android.os.Handler
import android.os.Looper
import com.example.channel.IEndpoint

object Core {

    private val anchor = Any()
    private val main = Handler(Looper.getMainLooper())

    @Volatile
    var peer: IEndpoint? = null

    fun begin() {
        main.post {
            synchronized(anchor) {
                Thread.sleep(600)
                peer?.exchange()
            }
        }
    }

    fun exchange() {
        synchronized(anchor) {
            Thread.sleep(50)
        }
    }
}
