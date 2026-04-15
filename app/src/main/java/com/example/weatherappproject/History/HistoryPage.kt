package com.example.weatherappproject.History

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.weatherappproject.R
import com.example.weatherappproject.databinding.ActivityHistoryPageBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener


class HistoryPage : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryPageBinding
    private lateinit var database: DatabaseReference
    private lateinit var weatherList: ArrayList<WeatherModel>



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryPageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val btnContinue = findViewById<ImageView>(R.id.back)

        btnContinue.setOnClickListener {
            onBackPressed()
        }

        weatherList = ArrayList()
        database = FirebaseDatabase.getInstance().getReference("WeatherData")

        binding.recycler.layoutManager = LinearLayoutManager(this)

        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                weatherList.clear()
                for (data in snapshot.children) {
                    val model = data.getValue(WeatherModel::class.java)
                    model?.let { weatherList.add(it) }
                }
                binding.recycler.adapter = WeatherHistoryAdapter(weatherList.reversed())
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@HistoryPage, "Failed: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}