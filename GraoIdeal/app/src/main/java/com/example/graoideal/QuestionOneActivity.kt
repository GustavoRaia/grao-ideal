package com.example.graoideal

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class QuestionOneActivity : AppCompatActivity(), IntensityFragment.OnIntensitySelectedListener {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question_one)
        
        // Load Fragment
        if (savedInstanceState == null) {
            val fragment = IntensityFragment.newInstance()
            fragment.setOnIntensitySelectedListener(this)
            
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit()
        }
    }
    
    override fun onIntensitySelected(intensity: String) {
        // Save answer and navigate to next question
        val intent = Intent(this, QuestionTwoActivity::class.java)
        intent.putExtra("intensity", intensity)
        startActivity(intent)
    }
}
