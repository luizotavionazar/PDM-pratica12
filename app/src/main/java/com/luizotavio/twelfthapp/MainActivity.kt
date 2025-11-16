package com.luizotavio.twelfthapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

import android.widget.ListView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val listView: ListView = findViewById(R.id.listView_destinos)

        val listaDeItens = listOf(
            Destino("Japão",R.drawable.japao,"Conheça o monte Fuji!"),
            Destino("Rússia",R.drawable.russia,"Explore a Praça Vermelha!"),
            Destino("Filipinas",R.drawable.filipinas,"Relaxe em praias tropicais!"),
            Destino("Groenlândia",R.drawable.groenlandia,"Veja geleiras gigantes!"),
            Destino("Mongólia",R.drawable.mongolia,"Cavalgue pelas estepes!"),
            Destino("Uganda",R.drawable.uganda,"Encontre gorilas nas montanhas!")
        )

        val adapter = AdapterOtimizado(this, listaDeItens)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val itemClicado = listaDeItens[position]
            val local = when (itemClicado.local) {
                "Japão" -> 1
                "Rússia" -> 2
                "Filipinas" -> 3
                "Groenlândia" -> 4
                "Mongólia" -> 5
                "Uganda" -> 6
                else -> 0
            }

            val intent = Intent(this, DetalhesDestinoActivity::class.java).apply {
                putExtra("LOCAL", local)
            }
            startActivity(intent)
        }
    }
}