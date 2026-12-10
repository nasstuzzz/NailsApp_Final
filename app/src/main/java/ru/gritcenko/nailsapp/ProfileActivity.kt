package ru.gritcenko.nailsapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import ru.gritcenko.nailsapp.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    private var _binding: ActivityProfileBinding? = null
    private val binding get() = _binding ?: throw IllegalStateException("Binding must not be null")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvAbout.setOnClickListener {
            startActivity(Intent(this, AuthorActivity::class.java))
        }

        binding.tvContact.setOnClickListener {
            Toast.makeText(this, "ТГ: @nasstuzzz", Toast.LENGTH_LONG).show()
        }

        binding.bottomNav.selectedItemId = R.id.nav_profile
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> { startActivity(Intent(this, HomeActivity::class.java)); true }
                R.id.nav_records -> { startActivity(Intent(this, RecordsActivity::class.java)); true }
                R.id.nav_favorites -> { startActivity(Intent(this, FavoritesActivity::class.java)); true }
                R.id.nav_profile -> true
                else -> false
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}