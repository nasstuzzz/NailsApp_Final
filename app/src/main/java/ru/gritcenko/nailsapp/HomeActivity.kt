package ru.gritcenko.nailsapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ru.gritcenko.nailsapp.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private var _binding: ActivityHomeBinding? = null
    private val binding get() = _binding ?: throw IllegalStateException("Binding must not be null")

    private var selectedMaster = "Не выбран"
    private var selectedService = "Не выбрана"
    private var favMaster = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Загружаем избранное
        val prefs = getSharedPreferences("NailsPrefs", MODE_PRIVATE)
        favMaster = prefs.getString("FAVORITE_MASTER", "") ?: ""
        if (favMaster == "Анастасия") binding.btnFav1.setImageResource(R.drawable.ic_fav_filled)
        if (favMaster == "Мария") binding.btnFav2.setImageResource(R.drawable.ic_fav_filled)

        // Клики по сердечкам
        binding.btnFav1.setOnClickListener {
            if (favMaster == "Анастасия") {
                favMaster = ""
                binding.btnFav1.setImageResource(R.drawable.ic_fav_outline)
            } else {
                favMaster = "Анастасия"
                binding.btnFav1.setImageResource(R.drawable.ic_fav_filled)
                binding.btnFav2.setImageResource(R.drawable.ic_fav_outline)
            }
            prefs.edit().putString("FAVORITE_MASTER", favMaster).apply()
        }

        binding.btnFav2.setOnClickListener {
            if (favMaster == "Мария") {
                favMaster = ""
                binding.btnFav2.setImageResource(R.drawable.ic_fav_outline)
            } else {
                favMaster = "Мария"
                binding.btnFav2.setImageResource(R.drawable.ic_fav_filled)
                binding.btnFav1.setImageResource(R.drawable.ic_fav_outline)
            }
            prefs.edit().putString("FAVORITE_MASTER", favMaster).apply()
        }

        // Выбор мастера
        binding.cardMaster1.setOnClickListener {
            binding.cardMaster1.setBackgroundResource(R.drawable.bg_card_selected)
            binding.cardMaster2.setBackgroundResource(R.drawable.bg_card)
            selectedMaster = "Анастасия"
        }
        binding.cardMaster2.setOnClickListener {
            binding.cardMaster2.setBackgroundResource(R.drawable.bg_card_selected)
            binding.cardMaster1.setBackgroundResource(R.drawable.bg_card)
            selectedMaster = "Мария"
        }

        // Выбор услуги
        binding.cardService1.setOnClickListener {
            binding.cardService1.setBackgroundResource(R.drawable.bg_card_selected)
            binding.cardService2.setBackgroundResource(R.drawable.bg_card)
            binding.cardService3.setBackgroundResource(R.drawable.bg_card)
            selectedService = "Маникюр"
        }
        binding.cardService2.setOnClickListener {
            binding.cardService2.setBackgroundResource(R.drawable.bg_card_selected)
            binding.cardService1.setBackgroundResource(R.drawable.bg_card)
            binding.cardService3.setBackgroundResource(R.drawable.bg_card)
            selectedService = "Покрытие гель-лак"
        }
        binding.cardService3.setOnClickListener {
            binding.cardService3.setBackgroundResource(R.drawable.bg_card_selected)
            binding.cardService1.setBackgroundResource(R.drawable.bg_card)
            binding.cardService2.setBackgroundResource(R.drawable.bg_card)
            selectedService = "Наращивание"
        }

        // Кнопка Далее
        binding.btnNext.setOnClickListener {
            val intent = Intent(this, CalendarActivity::class.java)
            intent.putExtra("MASTER_NAME", selectedMaster)
            intent.putExtra("SERVICE_NAME", selectedService)
            startActivity(intent)
        }

        // Нижнее меню
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_records -> { startActivity(Intent(this, RecordsActivity::class.java)); true }
                R.id.nav_favorites -> { startActivity(Intent(this, FavoritesActivity::class.java)); true }
                R.id.nav_profile -> { startActivity(Intent(this, ProfileActivity::class.java)); true }
                else -> false
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}