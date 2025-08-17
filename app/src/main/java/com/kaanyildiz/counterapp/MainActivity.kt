package com.kaanyildiz.counterapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.kaanyildiz.counterapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var counter = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ViewBinding başlat
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        enableEdgeToEdge()

        // Başlangıç değeri
        binding.textViewCounter.text = counter.toString()

        // + butonu
        binding.buttonPlus.setOnClickListener {
            counter++
            binding.textViewCounter.text = counter.toString()
        }

        // - butonu
        binding.buttonMinus.setOnClickListener {
            counter--
            binding.textViewCounter.text = counter.toString()
        }
    }


        private fun enableEdgeToEdge() {
            ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }


