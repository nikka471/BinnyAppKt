package com.example.binnyappkt.auth

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.binnyappkt.R

class SplashScreen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash_screen)

        // Delay for 2.5 seconds, then open SignupActivity
        Handler(Looper.getMainLooper()).postDelayed({

            val intent = Intent(this, SignupActivity::class.java)
            startActivity(intent)
            finish()

        }, 2500) // 2.5 seconds
    }
}