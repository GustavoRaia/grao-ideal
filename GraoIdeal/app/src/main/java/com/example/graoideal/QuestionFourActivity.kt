package com.example.graoideal

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity

class QuestionFourActivity : AppCompatActivity() {
    
    private lateinit var spinnerTime: Spinner
    private lateinit var switchSpecialOccasion: Switch
    private lateinit var btnFinish: Button
    private var selectedTime: String = "morning"
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question_four)
        
        spinnerTime = findViewById(R.id.spinnerTime)
        switchSpecialOccasion = findViewById(R.id.switchSpecialOccasion)
        btnFinish = findViewById(R.id.btnFinish)
        
        // Setup Spinner
        val timeOptions = arrayOf(
            getString(R.string.q4_morning),
            getString(R.string.q4_afternoon),
            getString(R.string.q4_evening),
            getString(R.string.q4_anytime)
        )
        
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, timeOptions)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerTime.adapter = adapter
        
        spinnerTime.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedTime = when (position) {
                    0 -> "morning"
                    1 -> "afternoon"
                    2 -> "evening"
                    3 -> "anytime"
                    else -> "morning"
                }
            }
            
            override fun onNothingSelected(parent: AdapterView<*>?) {
                selectedTime = "morning"
            }
        }
        
        btnFinish.setOnClickListener {
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("intensity", getIntent().getStringExtra("intensity"))
            intent.putExtra("milk", getIntent().getStringExtra("milk"))
            intent.putExtra("sweetness", getIntent().getStringExtra("sweetness"))
            intent.putExtra("time", selectedTime)
            intent.putExtra("special", switchSpecialOccasion.isChecked)
            startActivity(intent)
        }
    }
}
