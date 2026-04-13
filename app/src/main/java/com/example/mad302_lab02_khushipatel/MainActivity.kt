/**
 * Course: MAD302 - Lab 2
 * Description: Displays a list of products using RecyclerView
 */
package com.example.mad302_lab02_khushipatel

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // This RecyclerView displays the list of products
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val products = listOf(
            Product("Laptop", 1000.0, "Gaming laptop"),
            Product("Phone", 700.0, "Android phone"),
            Product("Tablet", 400.0, "Portable tablet"),
            Product("Headphones", 150.0, "Noise cancelling"),
            Product("Watch", 250.0, "Smartwatch"),
            Product("Camera", 900.0, "DSLR camera")
        )

        val adapter = ProductAdapter(products) { product ->
            val intent = Intent(this, DetailActivity::class.java)

            intent.putExtra("name", product.name)
            intent.putExtra("price", product.price)
            intent.putExtra("description", product.description)

            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}