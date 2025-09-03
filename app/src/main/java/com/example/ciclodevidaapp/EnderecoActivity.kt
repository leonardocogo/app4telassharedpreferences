package com.example.ciclodevidaapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class EnderecoActivity : AppCompatActivity() {

    private lateinit var etRua: EditText
    private lateinit var etCidade: EditText
    private val TAG = "EnderecoActivity"

    private var nome: String = ""
    private var email: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_endereco)
        Log.i(TAG, "onCreate")

        etRua = findViewById(R.id.etRua)
        etCidade = findViewById(R.id.etCidade)

        nome = intent.getStringExtra(NavKeys.EX_NOME) ?: Prefs.getString(this, Prefs.K_NOME).orEmpty()
        email = intent.getStringExtra(NavKeys.EX_EMAIL) ?: Prefs.getString(this, Prefs.K_EMAIL).orEmpty()

        etRua.setText(Prefs.getString(this, Prefs.K_RUA) ?: "")
        etCidade.setText(Prefs.getString(this, Prefs.K_CIDADE) ?: "")

        findViewById<Button>(R.id.btnVoltarEndereco).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnProximoEndereco).setOnClickListener {
            val i = Intent(this, PreferenciasActivity::class.java).apply {
                putExtra(NavKeys.EX_NOME, nome)
                putExtra(NavKeys.EX_EMAIL, email)
                putExtra(NavKeys.EX_RUA, etRua.text.toString())
                putExtra(NavKeys.EX_CIDADE, etCidade.text.toString())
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
            Prefs.K_RUA to etRua.text.toString(),
            Prefs.K_CIDADE to etCidade.text.toString()
        ))
    }

    override fun onStop() { super.onStop(); Log.i(TAG, "onStop") }
    override fun onRestart() { super.onRestart(); Log.i(TAG, "onRestart") }
    override fun onDestroy() { super.onDestroy(); Log.i(TAG, "onDestroy") }
}
