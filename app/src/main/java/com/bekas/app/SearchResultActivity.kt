package com.bekas.app

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SearchResultActivity : AppCompatActivity() {

    private lateinit var kategoriAdapter: KategoriAdapter
    private lateinit var rvKategori: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search_result)

        val query = intent.getStringExtra("query") ?: ""

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val searchInput = findViewById<EditText>(R.id.searchInput)

        rvKategori = findViewById(R.id.rvKategori)
        rvKategori.layoutManager = LinearLayoutManager(this)

        // Data dummy kategori
        val kategoriList = listOf(
            "Tas Pria",
            "Tas Wanita",
            "Laptop",
            "Handphone",
            "Mouse",
            "Keyboard",
            "Elektronik",
            "Aksesoris",
            "Perabotan",
            "Fashion"
        )

        kategoriAdapter = KategoriAdapter(kategoriList) { kategori ->
            val intent = Intent(this, ProductListActivity::class.java)
            intent.putExtra("kategori", kategori)
            startActivity(intent)
        }
        rvKategori.adapter = kategoriAdapter

        searchInput.setText(query)

        btnBack.setOnClickListener { finish() }

        searchInput.setOnEditorActionListener { _, _, _ ->
            recreate()
            true
        }
    }
}
