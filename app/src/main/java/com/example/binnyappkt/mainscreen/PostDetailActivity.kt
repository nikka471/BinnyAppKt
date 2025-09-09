package com.example.binnyappkt.mainscreen

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.binnyappkt.R

class PostDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_post_detail)

        val title = intent.getStringExtra("title")
        val body = intent.getStringExtra("body")

        val titleTextView = findViewById<TextView>(R.id.textDetailTitle)
        val bodyTextView = findViewById<TextView>(R.id.textDetailBody)

        titleTextView.text = title
        bodyTextView.text = body
    }
}