
package com.example.ciclodevidaapp

import android.content.Context
import android.content.SharedPreferences

object Prefs {
    private const val FILE = "user_prefs"

    const val K_NOME = "nome"
    const val K_EMAIL = "email"
    const val K_RUA = "rua"
    const val K_CIDADE = "cidade"
    const val K_NEWS = "newsletter"
    const val K_TEMA = "tema" // "Claro" | "Escuro"

    private fun sp(ctx: Context): SharedPreferences =
        ctx.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    fun save(ctx: Context, pairs: Map<String, Any?>) {
        val e = sp(ctx).edit()
        pairs.forEach { (k, v) ->
            when (v) {
                is String? -> e.putString(k, v)
                is Boolean -> e.putBoolean(k, v)
                else -> {}
            }
        }
        e.apply()
    }

    fun getString(ctx: Context, key: String): String? = sp(ctx).getString(key, null)
    fun getBool(ctx: Context, key: String): Boolean = sp(ctx).getBoolean(key, false)
}
