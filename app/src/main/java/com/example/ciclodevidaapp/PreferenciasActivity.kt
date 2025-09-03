package com.example.ciclodevidaapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PreferenciasActivity : AppCompatActivity() {

    private lateinit var swNews: Switch
    private lateinit var spTema: Spinner
    private val TAG = "PreferenciasActivity"

    private var nome: String = ""
    private var email: String = ""
    private var rua: String = ""
    private var cidade: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preferencias)
        Log.i(TAG, "onCreate")

        swNews = findViewById(R.id.swNews)
        spTema = findViewById(R.id.spTema)

        nome = intent.getStringExtra(NavKeys.EX_NOME) ?: Prefs.getString(this, Prefs.K_NOME).orEmpty()
        email = intent.getStringExtra(NavKeys.EX_EMAIL) ?: Prefs.getString(this, Prefs.K_EMAIL).orEmpty()
        rua = intent.getStringExtra(NavKeys.EX_RUA) ?: Prefs.getString(this, Prefs.K_RUA).orEmpty()
        cidade = intent.getStringExtra(NavKeys.EX_CIDADE) ?: Prefs.getString(this, Prefs.K_CIDADE).orEmpty()

        val temas = listOf("Claro", "Escuro")
        spTema.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, temas)

        swNews.isChecked = Prefs.getBool(this, Prefs.K_NEWS)
        val temaSalvo = Prefs.getString(this, Prefs.K_TEMA) ?: "Claro"
        spTema.setSelection(if (temaSalvo == "Escuro") 1 else 0)

        findViewById<Button>(R.id.btnVoltarPref).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnProximoPref).setOnClickListener {
            val i = Intent(this, ResumoActivity::class.java).apply {
                putExtra(NavKeys.EX_NOME, nome)
                putExtra(NavKeys.EX_EMAIL, email)
                putExtra(NavKeys.EX_RUA, rua)
                putExtra(NavKeys.EX_CIDADE, cidade)
                putExtra(NavKeys.EX_NEWS, swNews.isChecked)
                putExtra(NavKeys.EX_TEMA, spTema.selectedItem.toString())
            }
            startActivity(i)
        }
    }

    override fun onStart() { super.onStart(); Log.i(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.i(TAG, "onResume") }

    override fun onPause() {
        super.onPause()
        Log.i(TAG, "onPause (salvando rascunho)")
        Prefs.save(this, mapOf(
            Prefs.K_NEWS to swNews.isChecked,
            Prefs.K_TEMA to spTema.selectedItem.toString()
        ))
    }

    override fun onStop() { super.onStop(); Log.i(TAG, "onStop") }
    override fun onRestart() { super.onRestart(); Log.i(TAG, "onRestart") }
    override fun onDestroy() { super.onDestroy(); Log.i(TAG, "onDestroy") }
}
