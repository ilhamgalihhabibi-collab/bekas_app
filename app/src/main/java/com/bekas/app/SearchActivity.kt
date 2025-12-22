package com.bekas.app

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView

class SearchActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val searchInput = findViewById<EditText>(R.id.searchInput)

        btnBack.setOnClickListener {
            finish()
        }

        // Ketika user tekan enter, pindah ke hasil pencarian
        searchInput.setOnEditorActionListener { _, _, _ ->
            val intent = Intent(this, SearchResultActivity::class.java)
            intent.putExtra("query", searchInput.text.toString())
            startActivity(intent)
            true
        }
    }
}
