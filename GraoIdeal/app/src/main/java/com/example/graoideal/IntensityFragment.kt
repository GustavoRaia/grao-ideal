package com.example.graoideal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.fragment.app.Fragment

class IntensityFragment : Fragment() {
    
    interface OnIntensitySelectedListener {
        fun onIntensitySelected(intensity: String)
    }
    
    private var listener: OnIntensitySelectedListener? = null
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_intensity, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val rgIntensity = view.findViewById<RadioGroup>(R.id.rgIntensity)
        val btnNext = view.findViewById<Button>(R.id.btnNext)
        
        btnNext.setOnClickListener {
            val selectedId = rgIntensity.checkedRadioButtonId
            if (selectedId != -1) {
                val selectedRadioButton = view.findViewById<RadioButton>(selectedId)
                val intensity = when (selectedId) {
                    R.id.rbLight -> "light"
                    R.id.rbMedium -> "medium"
                    R.id.rbStrong -> "strong"
                    else -> "medium"
                }
                listener?.onIntensitySelected(intensity)
            } else {
                Toast.makeText(context, "Por favor, selecione uma opção", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    fun setOnIntensitySelectedListener(listener: OnIntensitySelectedListener) {
        this.listener = listener
    }
    
    companion object {
        fun newInstance() = IntensityFragment()
    }
}
