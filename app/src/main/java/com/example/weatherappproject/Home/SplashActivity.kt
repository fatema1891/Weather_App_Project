package com.example.weatherappproject.Home

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.example.weatherappproject.History.HistoryPage
import com.example.weatherappproject.Login.SignInActivity
import com.example.weatherappproject.R

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val sharedPreferences: SharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE)
        val key = sharedPreferences.getString("profileKey", null)

        val btnHistory = findViewById<CardView>(R.id.card1)
        val btnContinue = findViewById<CardView>(R.id.card2)

        btnHistory.setOnClickListener {
            if (key != null) {
                val intent = Intent(this, HistoryPage::class.java)
                startActivity(intent)
            } else {
                val intent = Intent(this,SignInActivity::class.java)
                startActivity(intent)
            }
        }

        btnContinue.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}