package com.example.teste2

import android.app.Activity
import android.os.Bundle
import android.util.Log
import android.widget.Toast

class MainActivity : Activity() {
    private val tag = "CicloDeVida"
    private var launchCount = 0
    private val keyLaunchCount = "keyLaunchCount"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // ← LINHA ADICIONADA AQUI!

        launchCount = savedInstanceState?.getInt(keyLaunchCount, 0) ?: 0
        launchCount++
        Toast.makeText(this, "Bem-vindo(a) a UNINORTE!", Toast.LENGTH_SHORT).show()
        Toast.makeText(this, "onCreate() #$launchCount", Toast.LENGTH_SHORT).show()
        Log.d(tag, "onCreate() chamado. launchCount=$launchCount")
    }

    override fun onStart() {
        super.onStart()
        Toast.makeText(this, "onStart() chamado", Toast.LENGTH_SHORT).show()
        Log.d(tag, "onStart()")
    }

    override fun onResume() {
        super.onResume()
        Toast.makeText(this, "onResume() chamado", Toast.LENGTH_SHORT).show()
        Log.d(tag, "onResume()")
    }

    override fun onPause() {
        Toast.makeText(this, "onPause() chamado — app saindo da frente", Toast.LENGTH_SHORT).show()
        Log.d(tag, "onPause()")
        super.onPause()
    }

    override fun onStop() {
        Toast.makeText(this, "onStop() chamado — app ficou invisível", Toast.LENGTH_SHORT).show()
        Log.d(tag, "onStop()")
        super.onStop()
    }

    override fun onRestart() {
        Toast.makeText(this, "onRestart() chamado — voltando ao app", Toast.LENGTH_SHORT).show()
        Log.d(tag, "onRestart()")
        super.onRestart()
    }

    override fun onDestroy() {
        Toast.makeText(this, "onDestroy() chamado — Activity será destruída", Toast.LENGTH_SHORT).show()
        Log.d(tag, "onDestroy()")
        super.onDestroy()
    }

    override fun onUserInteraction() {
        Toast.makeText(this, "onUserInteraction() — usuário interagiu", Toast.LENGTH_SHORT).show()
        Log.d(tag, "onUserInteraction()")
        super.onUserInteraction()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(keyLaunchCount, launchCount)
        Log.d(tag, "onSaveInstanceState() chamado. launchCount=$launchCount salvo")
    }
}