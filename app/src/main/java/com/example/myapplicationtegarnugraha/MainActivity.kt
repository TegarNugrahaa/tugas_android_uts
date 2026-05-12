package com.example.myapplicationtegarnugraha

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rvFood = findViewById<RecyclerView>(R.id.rvFood)
        val foodList = listOf(
            Food("Nasi Goreng", "Nasi goreng spesial dengan telur dan ayam.", "Rp 25.000", android.R.drawable.ic_menu_gallery),
            Food("Mie Ayam", "Mie ayam dengan pangsit rebus dan bakso.", "Rp 18.000", android.R.drawable.ic_menu_gallery),
            Food("Sate Ayam", "10 tusuk sate ayam dengan bumbu kacang lezat.", "Rp 30.000", android.R.drawable.ic_menu_gallery),
            Food("Gado-Gado", "Sayuran segar dengan siraman bumbu kacang.", "Rp 20.000", android.R.drawable.ic_menu_gallery),
            Food("Bakso", "Bakso daging sapi asli dengan kuah gurih.", "Rp 15.000", android.R.drawable.ic_menu_gallery),
            Food("Ayam Penyet", "Ayam goreng penyet dengan sambal pedas mantap.", "Rp 22.000", android.R.drawable.ic_menu_gallery),
            Food("Es Teh Manis", "Minuman segar pelepas dahaga.", "Rp 5.000", android.R.drawable.ic_menu_gallery),
            Food("Es Jeruk", "Jeruk peras asli yang kaya vitamin C.", "Rp 7.000", android.R.drawable.ic_menu_gallery)
        )

        rvFood.layoutManager = LinearLayoutManager(this)
        rvFood.adapter = FoodAdapter(foodList) { food ->
            val intent = Intent(this, OrderSuccessActivity::class.java)
            intent.putExtra("FOOD_NAME", food.name)
            startActivity(intent)
        }
    }
}