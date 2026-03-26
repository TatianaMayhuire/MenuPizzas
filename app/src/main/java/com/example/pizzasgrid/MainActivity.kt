package com.example.pizzasgrid

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.GridView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    lateinit var grid: GridView

    val nombres = arrayOf(
        "Margherita",
        "Pepperoni",
        "Hawaiana",
        "Vegetariana",
        "4 Quesos",
        "BBQ"
    )

    val imagenes = intArrayOf(
        R.drawable.pizza1,
        R.drawable.pizza2,
        R.drawable.pizza3,
        R.drawable.pizza4,
        R.drawable.pizza5,
        R.drawable.pizza6
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ESTA LÍNEA FALTABA
        grid = findViewById(R.id.gridPizzas)

        val adapter = PizzaAdapter(this, nombres, imagenes)
        grid.adapter = adapter

        grid.setOnItemClickListener { _, _, position, _ ->

            Toast.makeText(
                this,
                "Pizza: ${nombres[position]}",
                Toast.LENGTH_SHORT
            ).show()

        }
    }
}