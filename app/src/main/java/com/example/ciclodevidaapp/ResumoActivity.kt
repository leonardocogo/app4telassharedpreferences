package com.example.ciclodevidaapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ResumoActivity : AppCompatActivity() {

    private val TAG = "ResumoActivity"

    private lateinit var tvNome: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvRua: TextView
    private lateinit var tvCidade: TextView
    private lateinit var tvNews: TextView
    private lateinit var tvTema: TextView

    private var nome = ""
    private var email = ""
    private var rua = ""
    private var cidade = ""
    private var news = false
    private var tema = "Claro"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resumo)
        Log.i(TAG, "onCreate")

        tvNome = findViewById(R.id.tvNome)
        tvEmail = findViewById(R.id.tvEmail)
        tvRua = findViewById(R.id.tvRua)
        tvCidade = findViewById(R.id.tvCidade)
        tvNews = findViewById(R.id.tvNews)
        tvTema = findViewById(R.id.tvTema)

        nome = intent.getStringExtra(NavKeys.EX_NOME) ?: Prefs.getString(this, Prefs.K_NOME).orEmpty()
        email = intent.getStringExtra(NavKeys.EX_EMAIL) ?: Prefs.getString(this, Prefs.K_EMAIL).orEmpty()
        rua = intent.getStringExtra(NavKeys.EX_RUA) ?: Prefs.getString(this, Prefs.K_RUA).orEmpty()
        cidade = intent.getStringExtra(NavKeys.EX_CIDADE) ?: Prefs.getString(this, Prefs.K_CIDADE).orEmpty()
        news = intent.getBooleanExtra(NavKeys.EX_NEWS, Prefs.getBool(this, Prefs.K_NEWS))
        tema = intent.getStringExtra(NavKeys.EX_TEMA) ?: (Prefs.getString(this, Prefs.K_TEMA) ?: "Claro")

        preencherResumo()

        findViewById<Button>(R.id.btnEditarPerfil).setOnClickListener {
            startActivity(Intent(this, PerfilActivity::class.java))
            finish()
        }

        findViewById<Button>(R.id.btnFinalizar).setOnClickListener {
            Prefs.save(this, mapOf(
                Prefs.K_NOME to nome,
                Prefs.K_EMAIL to email,
                Prefs.K_RUA to rua,
                Prefs.K_CIDADE to cidade,
                Prefs.K_NEWS to news,
                Prefs.K_TEMA to tema
            ))
            Toast.makeText(this, "Salvo com sucesso!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun preencherResumo() {
        tvNome.text = "Nome: $nome"
        tvEmail.text = "E-mail: $email"
        tvRua.text = "Rua: $rua"
        tvCidade.text = "Cidade: $cidade"
        tvNews.text = "Newsletter: ${if (news) "Sim" else "Não"}"
        tvTema.text = "Tema: $tema"
    }

    override fun onStart() { super.onStart(); Log.i(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.i(TAG, "onResume") }
    override fun onPause() { super.onPause(); Log.i(TAG, "onPause") }
    override fun onStop() { super.onStop(); Log.i(TAG, "onStop") }
    override fun onRestart() { super.onRestart(); Log.i(TAG, "onRestart") }
    override fun onDestroy() { super.onDestroy(); Log.i(TAG, "onDestroy") }
}
