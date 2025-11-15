package com.example.graoideal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class QuestionTwoActivity : AppCompatActivity() {
    
    private lateinit var cbNoMilk: CheckBox
    private lateinit var cbLittleMilk: CheckBox
    private lateinit var cbLotsMilk: CheckBox
    private lateinit var cbFoam: CheckBox
    private lateinit var btnNext: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question_two)
        
        cbNoMilk = findViewById(R.id.cbNoMilk)
        cbLittleMilk = findViewById(R.id.cbLittleMilk)
        cbLotsMilk = findViewById(R.id.cbLotsMilk)
        cbFoam = findViewById(R.id.cbFoam)
        btnNext = findViewById(R.id.btnNext)
        
        // Only one checkbox can be selected at a time
        val checkboxes = listOf(cbNoMilk, cbLittleMilk, cbLotsMilk, cbFoam)
        checkboxes.forEach { checkbox ->
            checkbox.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    checkboxes.filter { it != checkbox }.forEach { it.isChecked = false }
                }
            }
        }
        
        btnNext.setOnClickListener {
            val milkPreference = when {
                cbNoMilk.isChecked -> "no_milk"
                cbLittleMilk.isChecked -> "little_milk"
                cbLotsMilk.isChecked -> "lots_milk"
                cbFoam.isChecked -> "foam"
                else -> null
            }
            
            if (milkPreference != null) {
                val intent = Intent(this, QuestionThreeActivity::class.java)
                intent.putExtra("intensity", getIntent().getStringExtra("intensity"))
                intent.putExtra("milk", milkPreference)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Por favor, selecione uma opção", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
