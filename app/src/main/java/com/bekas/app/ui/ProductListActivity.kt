package com.bekas.app.ui

import Product
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bekas.app.R
import com.bekas.app.adapter.ProductAdapter
import com.bekas.app.model.Product

class ProductListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_list)

        recyclerView = findViewById(R.id.recyclerProduct)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        val products = listOf(
            Product("Tas Kulit Pria", "Rp 150.000", R.drawable.tas1),
            Product("Tas Selempang Pria", "Rp 120.000", R.drawable.tas2),
            Product("Tas Kerja Pria", "Rp 200.000", R.drawable.tas3),
            Product("Tas Branded Pria", "Rp 250.000", R.drawable.tas4)
        )

        recyclerView.adapter = ProductAdapter(products)
    }
}
