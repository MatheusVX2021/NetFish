package com.bigmatheus.netfish.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bigmatheus.netfish.MainActivity
import com.bigmatheus.netfish.data.local.dtbase.AppDatabase
import com.bigmatheus.netfish.data.repository.UserRepository
import kotlinx.coroutines.launch

class LauncherActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val database = AppDatabase.getDatabase(this)
        val userRepository = UserRepository(database.userDao())

        lifecycleScope.launch {
            val users = userRepository.getAllUsers()
            
            if (users.isEmpty()) {
                // Ir a SetupActivity si no hay usuario
                startActivity(Intent(this@LauncherActivity, SetupActivity::class.java))
            } else {
                // Ir a MainActivity si ya existe un usuario
                startActivity(Intent(this@LauncherActivity, MainActivity::class.java))
            }
            finish() // Cerramos LauncherActivity para que no quede en el stack
        }
    }
}
