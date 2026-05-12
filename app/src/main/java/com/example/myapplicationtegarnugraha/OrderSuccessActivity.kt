package com.example.myapplicationtegarnugraha

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OrderSuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_success)

        val foodName = intent.getStringExtra("FOOD_NAME") ?: "Makanan"
        val tvMessage = findViewById<TextView>(R.id.tvSuccessMessage)
        tvMessage.text = "Pesanan $foodName Anda sedang diproses. Mohon tunggu sebentar."

        val btnBack = findViewById<Button>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }
}