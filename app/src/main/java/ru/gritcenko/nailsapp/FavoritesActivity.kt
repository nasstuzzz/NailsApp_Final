package ru.gritcenko.nailsapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ru.gritcenko.nailsapp.databinding.ActivityFavoritesBinding

class FavoritesActivity : AppCompatActivity() {

    private var _binding: ActivityFavoritesBinding? = null
    private val binding get() = _binding ?: throw IllegalStateException("Binding must not be null")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityFavoritesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences("NailsPrefs", MODE_PRIVATE)
        val favMaster = prefs.getString("FAVORITE_MASTER", "")

        if (favMaster.isNullOrEmpty()) {
            binding.tvFavMasterName.text = "Нет избранных мастеров"
            binding.tvFavMasterInfo.text = "Нажмите на сердечко на главной"
        } else {
            binding.tvFavMasterName.text = favMaster
            binding.tvFavMasterInfo.text = "★ 5.0 · Любимый мастер"
        }

        binding.bottomNav.selectedItemId = R.id.nav_favorites
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> { startActivity(Intent(this, HomeActivity::class.java)); true }
                R.id.nav_records -> { startActivity(Intent(this, RecordsActivity::class.java)); true }
                R.id.nav_favorites -> true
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