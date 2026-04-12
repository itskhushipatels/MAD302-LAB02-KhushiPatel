/**
 * Course: MAD302 - Lab 2
 * Description: Displays full product details
 */
package com.example.mad302_lab02_khushipatel

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val name = intent.getStringExtra("name") ?: "Unknown"
        val price = intent.getDoubleExtra("price", 0.0)
        val description = intent.getStringExtra("description") ?: "No description"

        findViewById<TextView>(R.id.tvName).text = name
        findViewById<TextView>(R.id.tvPrice).text = "$$price"
        findViewById<TextView>(R.id.tvDescription).text = description
    }
}