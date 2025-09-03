package com.example.ciclodevidaapp

import com.example.ciclodevidaapp.NavKeys
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import kotlin.jvm.java
class PerfilActivity : AppCompatActivity() {

    private lateinit var etNome: EditText
    private lateinit var etEmail: EditText
    private val TAG = "PerfilActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)
        Log.i(TAG, "onCreate")

        etNome = findViewById(R.id.etNome)
        etEmail = findViewById(R.id.etEmail)

        etNome.setText(Prefs.getString(this, Prefs.K_NOME) ?: "")
        etEmail.setText(Prefs.getString(this, Prefs.K_EMAIL) ?: "")

        findViewById<Button>(R.id.btnProximoPerfil).setOnClickListener {
            val i = Intent(this, EnderecoActivity::class.java).apply {
                putExtra(NavKeys.EX_NOME, etNome.text.toString())
                putExtra(NavKeys.EX_EMAIL, etEmail.text.toString())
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
            Prefs.K_NOME to etNome.text.toString(),
            Prefs.K_EMAIL to etEmail.text.toString()
        ))
    }

    override fun onStop() { super.onStop(); Log.i(TAG, "onStop") }
    override fun onRestart() { super.onRestart(); Log.i(TAG, "onRestart") }
    override fun onDestroy() { super.onDestroy(); Log.i(TAG, "onDestroy") }
}
