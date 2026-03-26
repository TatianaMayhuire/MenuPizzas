package com.example.pizzasgrid

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class PizzaAdapter(
    var context: Context,
    var nombres: Array<String>,
    var imagenes: IntArray
) : BaseAdapter() {

    override fun getCount(): Int {
        return nombres.size
    }

    override fun getItem(position: Int): Any {
        return nombres[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, view: View?, parent: ViewGroup?): View {

        val inflater = LayoutInflater.from(context)
        val vista = inflater.inflate(R.layout.item_pizza, null)

        val imagen = vista.findViewById<ImageView>(R.id.imgPizza)
        val texto = vista.findViewById<TextView>(R.id.txtPizza)

        imagen.setImageResource(imagenes[position])
        texto.text = nombres[position]

        return vista
    }
}