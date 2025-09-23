package com.example.teste2

import android.app.Activity
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val tag = "CicloDeVida"
    private var launchCount = 0
    private val keyLaunchCount = "keyLaunchCount"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Recupera o valor salvo ao rotacionar a tela
        launchCount = savedInstanceState?.getInt(keyLaunchCount) ?: 0

        // Incrementa o contador
        launchCount++

        // Atualiza o TextView com o novo valor do contador
        val txtContador = findViewById<TextView>(R.id.txtContador)
        txtContador.text = "Contador: $launchCount"

        // Mostra mensagens de boas-vindas
        Toast.makeText(this, "Bem-vindo(a) à UNINORTE!", Toast.LENGTH_SHORT).show()
        Toast.makeText(this, "onCreate() #$launchCount", Toast.LENGTH_LONG).show()
        Log.d(tag, "onCreate() chamado. launchCount = $launchCount")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(keyLaunchCount, launchCount)
        Log.d(tag, "onSaveInstanceState() chamado. launchCount = $launchCount salvo")
    }

    override fun onStart() {
        super.onStart()
        Log.d(tag, "onStart()")
    }

    override fun onResume() {
        super.onResume()
        Log.d(tag, "onResume()")
    }

    override fun onPause() {
        Log.d(tag, "onPause()")
        super.onPause()
    }

    override fun onStop() {
        Log.d(tag, "onStop()")
        super.onStop()
    }

    override fun onRestart() {
        Log.d(tag, "onRestart()")
        super.onRestart()
    }

    override fun onDestroy() {
        Log.d(tag, "onDestroy()")
        super.onDestroy()
    }

    override fun onUserInteraction() {
        Log.d(tag, "onUserInteraction()")
        super.onUserInteraction()
    }
}
