package ru.gritcenko.nailsapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import org.json.JSONObject
import ru.gritcenko.nailsapp.databinding.ActivitySuccessBinding

class SuccessActivity : AppCompatActivity() {

    private var _binding: ActivitySuccessBinding? = null
    private val binding get() = _binding ?: throw IllegalStateException("Binding must not be null")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivitySuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val masterName = intent.getStringExtra("MASTER_NAME") ?: "Мастер"
        val serviceName = intent.getStringExtra("SERVICE_NAME") ?: "Услуга"
        val time = intent.getStringExtra("TIME") ?: "12:00"
        val date = intent.getStringExtra("DATE") ?: "26 декабря"

        binding.tvSuccessDetails.text = "$masterName\n$date в $time\nна услугу «$serviceName»"

        binding.btnDone.setOnClickListener {
            saveRecord(masterName, serviceName, date, time)
            val intent = Intent(this, RecordsActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }

    private fun saveRecord(master: String, service: String, date: String, time: String) {
        val prefs = getSharedPreferences("NailsPrefs", MODE_PRIVATE)
        val recordsJson = prefs.getString("RECORDS_LIST", "[]")
        val jsonArray = JSONArray(recordsJson)
        val newRecord = JSONObject().apply {
            put("MASTER", master)
            put("SERVICE", service)
            put("DATE", date)
            put("TIME", time)
        }
        jsonArray.put(newRecord)
        prefs.edit().putString("RECORDS_LIST", jsonArray.toString()).apply()
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}