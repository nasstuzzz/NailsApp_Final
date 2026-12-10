package ru.gritcenko.nailsapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import ru.gritcenko.nailsapp.databinding.ActivityCalendarBinding

class CalendarActivity : AppCompatActivity() {

    private var _binding: ActivityCalendarBinding? = null
    private val binding get() = _binding ?: throw IllegalStateException("Binding must not be null")

    private var selectedTime = "12:00"
    private var selectedDate = "26 декабря"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityCalendarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val masterName = intent.getStringExtra("MASTER_NAME") ?: "Мастер"
        val serviceName = intent.getStringExtra("SERVICE_NAME") ?: "Услуга"

        binding.btnBack.setOnClickListener { finish() }

        binding.calendarView.setOnDateChangeListener { _, _, month, dayOfMonth ->
            val monthNames = arrayOf("января", "февраля", "марта", "апреля", "мая", "июня", "июля", "августа", "сентября", "октября", "ноября", "декабря")
            selectedDate = "$dayOfMonth ${monthNames[month]}"
        }

        binding.btnTime1.setOnClickListener {
            binding.btnTime1.setBackgroundResource(R.drawable.bg_card_selected)
            binding.btnTime2.setBackgroundResource(R.drawable.bg_card)
            binding.btnTime3.setBackgroundResource(R.drawable.bg_card)
            selectedTime = "10:00"
        }
        binding.btnTime2.setOnClickListener {
            binding.btnTime2.setBackgroundResource(R.drawable.bg_card_selected)
            binding.btnTime1.setBackgroundResource(R.drawable.bg_card)
            binding.btnTime3.setBackgroundResource(R.drawable.bg_card)
            selectedTime = "12:00"
        }
        binding.btnTime3.setOnClickListener {
            binding.btnTime3.setBackgroundResource(R.drawable.bg_card_selected)
            binding.btnTime1.setBackgroundResource(R.drawable.bg_card)
            binding.btnTime2.setBackgroundResource(R.drawable.bg_card)
            selectedTime = "14:00"
        }

        binding.btnBook.setOnClickListener {
            if (isSlotBooked(masterName, selectedDate, selectedTime)) {
                Toast.makeText(this, "Это время уже занято! Выберите другое.", Toast.LENGTH_LONG).show()
            } else {
                val intent = Intent(this, SuccessActivity::class.java)
                intent.putExtra("MASTER_NAME", masterName)
                intent.putExtra("SERVICE_NAME", serviceName)
                intent.putExtra("TIME", selectedTime)
                intent.putExtra("DATE", selectedDate)
                startActivity(intent)
            }
        }
    }

    private fun isSlotBooked(master: String, date: String, time: String): Boolean {
        val prefs = getSharedPreferences("NailsPrefs", MODE_PRIVATE)
        val recordsJson = prefs.getString("RECORDS_LIST", "[]")
        val jsonArray = JSONArray(recordsJson)
        for (i in 0 until jsonArray.length()) {
            val record = jsonArray.getJSONObject(i)
            if (record.getString("MASTER") == master && record.getString("DATE") == date && record.getString("TIME") == time) {
                return true
            }
        }
        return false
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}