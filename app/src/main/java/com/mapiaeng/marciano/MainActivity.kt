package com.mapiaeng.marciano

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

/**
 * Única Activity do aplicativo. Hospeda o NavHostFragment, que troca entre as
 * telas (Principal, Resposta, Operações e Histórico) usando o Navigation Component.
 */
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}
