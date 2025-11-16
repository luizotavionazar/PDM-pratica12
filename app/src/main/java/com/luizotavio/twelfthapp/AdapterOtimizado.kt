package com.luizotavio.twelfthapp

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
class AdapterOtimizado(private val context: Context, private val dados: List<Destino>) : BaseAdapter() {
    private val layoutInflater = LayoutInflater.from(context)

    private class ViewHolder(view: View) {
        val local: TextView = view.findViewById(R.id.item_texto)
        val imagem: ImageView = view.findViewById(R.id.item_imagem)
        val descricao: TextView = view.findViewById(R.id.item_descricao)
    }

    override fun getCount(): Int {
        return dados.size
    }

    override fun getItem(position: Int): Any {
        return dados[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val viewHolder: ViewHolder

        if (convertView == null) {
            Log.d("AdapterOtimizado", "SOLUÇÃO 1: Inflou um NOVO XML para a posição $position")
            view = layoutInflater.inflate(R.layout.layout_item_linha, parent, false)

            viewHolder = ViewHolder(view)
            view.tag = viewHolder
            Log.d("AdapterOtimizado", "SOLUÇÃO 2: findViewById() chamado UMA SÓ VEZ para a posição $position")
        } else {
            Log.d("AdapterOtimizado", ">>> REUTILIZANDO view existente para a posição $position <<<")
            view = convertView
            viewHolder = view.tag as ViewHolder
        }

        val item = dados[position]
        viewHolder.local.text = item.local
        viewHolder.imagem.setImageResource(item.imagem)
        viewHolder.descricao.text = item.descricao
        return view
    }
}