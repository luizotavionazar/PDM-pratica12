package com.luizotavio.twelfthapp

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetalhesDestinoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_activity_detalhes)
        val local = intent.getIntExtra("LOCAL", 0)

        val tvLocal : TextView = findViewById(R.id.tituloLocal)
        val ivImagem : ImageView = findViewById(R.id.imagemLocal)
        val tvDescricao : TextView = findViewById(R.id.descricaoLocal)
        val btConhecer : Button = findViewById(R.id.botao)

        when (local) {
            1 -> {
                tvLocal.text = "Japão"
                tvDescricao.text = "Terra onde tradição e tecnologia andam lado a lado.\n\nTemplos antigos, cerejeiras em flor e cidades cheias de luzes fazem do Japão um lugar único.\n\nDo Monte Fuji aos bairros futuristas de Tóquio, cada canto parece saído de um filme."
                ivImagem.setImageResource(R.drawable.japao)
            }
            2 -> {
                tvLocal.text = "Rússia"
                tvDescricao.text = "Um país de dimensões gigantescas, com cidades históricas e paisagens geladas.\n\nEm Moscou e São Petersburgo, palácios e praças contam séculos de história.\n\nNo inverno, o frio é intenso, mas o charme da arquitetura e da cultura russa aquece qualquer visita."
                ivImagem.setImageResource(R.drawable.russia)
            }
            3 -> {
                tvLocal.text = "Filipinas"
                tvDescricao.text = "Um paraíso tropical com ilhas cercadas por águas azuis e areia clara.\n\nAs Filipinas são perfeitas para quem gosta de mar, mergulho e natureza.\n\nPequenas vilas, coqueiros e pores do sol vibrantes completam o clima de descanso e aventura."
                ivImagem.setImageResource(R.drawable.filipinas)
            }
            4 -> {
                tvLocal.text = "Groenlândia"
                tvDescricao.text = "Uma terra de gelo, silêncio e paisagens quase irreais.\n\nGeleiras, fiordes e enormes blocos de gelo desenham o horizonte.\n\nÉ o destino ideal para quem quer sentir a força da natureza e observar o céu estrelado, às vezes iluminado pela aurora boreal."
                ivImagem.setImageResource(R.drawable.groenlandia)
            }
            5 -> {
                tvLocal.text = "Mongólia"
                tvDescricao.text = "Imensos campos abertos, céus enormes e a vida simples dos nômades.\n\nNa Mongólia, as estepes parecem não ter fim, e cavalos fazem parte da rotina.\n\nDormir em uma tenda tradicional e sentir o vento frio do amanhecer é quase uma viagem no tempo."
                ivImagem.setImageResource(R.drawable.mongolia)
            }
            6 -> {
                tvLocal.text = "Uganda"
                tvDescricao.text = "Conhecida como a ‘pérola da África’, Uganda reúne montanhas, savanas e florestas densas.\n\nLá é possível ver gorilas em seu habitat natural e apreciar lagos e cachoeiras lindíssimos.\n\nUm destino perfeito para quem busca natureza intensa e vida selvagem de perto."
                ivImagem.setImageResource(R.drawable.uganda)
            }
            else -> {
                tvLocal.text = "ERRO"
                tvDescricao.text = "DESTINO INEXISTENTE"
                ivImagem.setImageResource(R.drawable.ic_launcher_foreground)
            }
        }

        btConhecer.setOnClickListener {
            Toast.makeText(
                this,
                "Quem sabe um dia \uD83D\uDE1C",
                Toast.LENGTH_SHORT
            ).show()
        }

    }
}