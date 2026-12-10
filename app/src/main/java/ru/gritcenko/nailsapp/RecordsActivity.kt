package ru.gritcenko.nailsapp

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import ru.gritcenko.nailsapp.databinding.ActivityRecordsBinding

class RecordsActivity : AppCompatActivity() {

    private var _binding: ActivityRecordsBinding? = null
    private val binding get() = _binding ?: throw IllegalStateException("Binding must not be null")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityRecordsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences("NailsPrefs", MODE_PRIVATE)
        val recordsJson = prefs.getString("RECORDS_LIST", "[]")
        val jsonArray = JSONArray(recordsJson)

        binding.llRecordsContainer.removeAllViews()

        if (jsonArray.length() == 0) {
            val tvEmpty = TextView(this)
            tvEmpty.text = "У вас пока нет активных записей"
            tvEmpty.textSize = 16f
            binding.llRecordsContainer.addView(tvEmpty)
        } else {
            for (i in 0 until jsonArray.length()) {
                val record = jsonArray.getJSONObject(i)
                val master = record.getString("MASTER")
                val service = record.getString("SERVICE")
                val date = record.getString("DATE")
                val time = record.getString("TIME")

                val cardView = LayoutInflater.from(this).inflate(R.layout.item_record, binding.llRecordsContainer, false)
                cardView.findViewById<TextView>(R.id.tvRecordDate).text = "$date, $time"
                cardView.findViewById<TextView>(R.id.tvRecordService).text = service
                cardView.findViewById<TextView>(R.id.tvRecordMaster).text = "Мастер: $master"

                cardView.findViewById<Button>(R.id.btnCancelRecord).setOnClickListener {
                    jsonArray.remove(i)
                    prefs.edit().putString("RECORDS_LIST", jsonArray.toString()).apply()
                    recreate()
                }
                binding.llRecordsContainer.addView(cardView)
            }
        }

        binding.bottomNav.selectedItemId = R.id.nav_records
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> { startActivity(Intent(this, HomeActivity::class.java)); true }
                R.id.nav_records -> true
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