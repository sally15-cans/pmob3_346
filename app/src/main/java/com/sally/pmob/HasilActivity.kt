package com.sally.pmob

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.sally.pmob.MainActivity.Companion.DATA_JK
import com.sally.pmob.MainActivity.Companion.DATA_NAMA
import com.sally.pmob.MainActivity.Companion.DATA_UMUR
import com.sally.pmob.MainActivity.Companion.DATA_USERNAME
import com.sally.pmob.databinding.ActivityHasilBinding
import com.sally.pmob.databinding.ActivityMainBinding


class HasilActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHasilBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHasilBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USERNAME)
        val umur = intent.getStringExtra(DATA_UMUR)
        val jk = intent.getStringExtra(DATA_JK)

        binding.apply {
            hasiloutput1.text = nama
            hasiloutput2.text = username
            hasiloutput3.text = umur
            hasiloutput4.text = jk


        }

    }
    companion object{}
}