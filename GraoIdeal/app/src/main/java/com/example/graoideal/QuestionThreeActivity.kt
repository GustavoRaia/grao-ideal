package com.example.graoideal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class QuestionThreeActivity : AppCompatActivity() {
    
    private lateinit var seekBarSweetness: SeekBar
    private lateinit var tvSweetnessValue: TextView
    private lateinit var btnNext: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question_three)
        
        seekBarSweetness = findViewById(R.id.seekBarSweetness)
        tvSweetnessValue = findViewById(R.id.tvSweetnessValue)
        btnNext = findViewById(R.id.btnNext)
        
        val sweetnessLabels = arrayOf("Amargo", "Meio termo", "Doce")
        
        seekBarSweetness.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tvSweetnessValue.text = sweetnessLabels[progress]
            }
            
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
        
        btnNext.setOnClickListener {
            val sweetness = when (seekBarSweetness.progress) {
                0 -> "bitter"
                1 -> "balanced"
                2 -> "sweet"
                else -> "balanced"
            }
            
            val intent = Intent(this, QuestionFourActivity::class.java)
            intent.putExtra("intensity", getIntent().getStringExtra("intensity"))
            intent.putExtra("milk", getIntent().getStringExtra("milk"))
            intent.putExtra("sweetness", sweetness)
            startActivity(intent)
        }
    }
}
