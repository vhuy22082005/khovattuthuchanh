package com.example.qckt02_khovttthchnh

import android.os.Bundle
import android.widget.Adapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.qckt02_khovttthchnh.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var b: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)
        b.rvVatTu.layoutManager = LinearLayoutManager(this)
        // Nút thêm
        b.btnThem.setOnClickListener { them_2108() }
    }
    private fun them_2108() {
        b.edtTenVatTu.error = null
        b.edtTonDau. error = null

        val ten = b.edtTenVatTu.text.toString().chuanHoaTen_2108()
        val sl = b.edtTonDau.text.toString().toIntOrNull()
    }
}