package ru.gritcenko.nailsapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ru.gritcenko.nailsapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // 1. Backing property: скрытая переменная и публичный геттер
    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding ?: throw IllegalStateException("Binding must not be null")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 2. Инициализация ViewBinding
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 3. Обращение к кнопке через binding (без findViewById)
        binding.btnStart.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }
    }

    // 4. Очистка binding при уничтожении Activity (защита от утечек памяти)
    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}