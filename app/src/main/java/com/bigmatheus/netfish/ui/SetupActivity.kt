package com.bigmatheus.netfish.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bigmatheus.netfish.MainActivity
import com.bigmatheus.netfish.data.local.dtbase.AppDatabase
import com.bigmatheus.netfish.data.local.entity.User
import com.bigmatheus.netfish.data.repository.UserRepository
import com.bigmatheus.netfish.databinding.ActivitySetupBinding
import kotlinx.coroutines.launch

class SetupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySetupBinding
    private var selectedImageUri: Uri? = null

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            binding.ivProfile.setImageURI(it)
            binding.ivProfile.imageTintList = null
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySetupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        binding.btnSelectImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.btnSubmit.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            
            if (name.isEmpty()) {
                binding.tilName.error = "Por favor ingresa un nombre"
                return@setOnClickListener
            }
            
            binding.tilName.error = null
            saveUserAndGoMain(name)
        }
    }

    private fun saveUserAndGoMain(userName: String) {
        val database = AppDatabase.getDatabase(this)
        val userRepository = UserRepository(database.userDao())

        lifecycleScope.launch {
            val newUser = User(
                name = userName,
                image = selectedImageUri?.toString()
            )
            
            try {
                userRepository.insert(newUser)
                
                val intent = Intent(this@SetupActivity, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            } catch (e: Exception) {
                Toast.makeText(this@SetupActivity, "Error al guardar: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
