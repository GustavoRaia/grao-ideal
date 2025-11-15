package com.example.graoideal

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    
    private lateinit var tvCoffeeName: TextView
    private lateinit var tvCoffeeDescription: TextView
    private lateinit var btnShare: Button
    private lateinit var btnLearnMore: Button
    private lateinit var btnContact: Button
    private lateinit var btnRestart: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)
        
        tvCoffeeName = findViewById(R.id.tvCoffeeName)
        tvCoffeeDescription = findViewById(R.id.tvCoffeeDescription)
        btnShare = findViewById(R.id.btnShare)
        btnLearnMore = findViewById(R.id.btnLearnMore)
        // btnContact = findViewById(R.id.btnContact)
        btnRestart = findViewById(R.id.btnRestart)
        
        // Get answers from intent
        val intensity = intent.getStringExtra("intensity") ?: "medium"
        val milk = intent.getStringExtra("milk") ?: "little_milk"
        val sweetness = intent.getStringExtra("sweetness") ?: "balanced"
        val time = intent.getStringExtra("time") ?: "morning"
        val special = intent.getBooleanExtra("special", false)
        
        // Calculate coffee recommendation
        val coffee = calculateCoffeeRecommendation(intensity, milk, sweetness, time, special)
        
        // Display result
        tvCoffeeName.text = coffee.name
        tvCoffeeDescription.text = coffee.description
        
        // Implicit Intent: Share result
        btnShare.setOnClickListener {
            val shareText = getString(R.string.share_text, coffee.name)
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, shareText)
                putExtra(Intent.EXTRA_SUBJECT, getString(R.string.share_subject))
                type = "text/plain"
            }
            startActivity(Intent.createChooser(shareIntent, "Compartilhar via"))
        }
        
        // Implicit Intent: Open web page
        btnLearnMore.setOnClickListener {
            val url = "https://pt.wikipedia.org/wiki/${coffee.name.replace(" ", "_")}"
            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(webIntent)
        }
        
        // Implicit Intent: Send email
        /* btnContact.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_EMAIL, arrayOf("contato@graoideal.com"))
                putExtra(Intent.EXTRA_SUBJECT, "Sugestão sobre: ${coffee.name}")
                putExtra(Intent.EXTRA_TEXT, "Olá! Gostaria de saber mais sobre o café ${coffee.name}.")
            }
            startActivity(Intent.createChooser(emailIntent, "Enviar email"))
        } */
        
        // Restart quiz
        btnRestart.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
    
    private fun calculateCoffeeRecommendation(
        intensity: String,
        milk: String,
        sweetness: String,
        time: String,
        special: Boolean
    ): CoffeeResult {
        
        // Special occasion gets Affogato
        if (special) {
            return CoffeeResult(
                getString(R.string.coffee_affogato),
                getString(R.string.coffee_affogato_desc)
            )
        }
        
        // Strong intensity preferences
        if (intensity == "strong") {
            return when {
                milk == "no_milk" -> CoffeeResult(
                    getString(R.string.coffee_espresso),
                    getString(R.string.coffee_espresso_desc)
                )
                milk == "foam" -> CoffeeResult(
                    getString(R.string.coffee_macchiato),
                    getString(R.string.coffee_macchiato_desc)
                )
                milk == "little_milk" -> CoffeeResult(
                    getString(R.string.coffee_flat_white),
                    getString(R.string.coffee_flat_white_desc)
                )
                else -> CoffeeResult(
                    getString(R.string.coffee_cappuccino),
                    getString(R.string.coffee_cappuccino_desc)
                )
            }
        }
        
        // Light intensity preferences
        if (intensity == "light") {
            return when {
                milk == "no_milk" -> CoffeeResult(
                    getString(R.string.coffee_americano),
                    getString(R.string.coffee_americano_desc)
                )
                milk == "lots_milk" -> CoffeeResult(
                    getString(R.string.coffee_latte),
                    getString(R.string.coffee_latte_desc)
                )
                sweetness == "sweet" -> CoffeeResult(
                    getString(R.string.coffee_mocha),
                    getString(R.string.coffee_mocha_desc)
                )
                else -> CoffeeResult(
                    getString(R.string.coffee_latte),
                    getString(R.string.coffee_latte_desc)
                )
            }
        }
        
        // Medium intensity (balanced)
        return when {
            sweetness == "sweet" && milk != "no_milk" -> CoffeeResult(
                getString(R.string.coffee_mocha),
                getString(R.string.coffee_mocha_desc)
            )
            milk == "foam" || milk == "little_milk" -> CoffeeResult(
                getString(R.string.coffee_cappuccino),
                getString(R.string.coffee_cappuccino_desc)
            )
            milk == "lots_milk" -> CoffeeResult(
                getString(R.string.coffee_latte),
                getString(R.string.coffee_latte_desc)
            )
            milk == "no_milk" -> CoffeeResult(
                getString(R.string.coffee_americano),
                getString(R.string.coffee_americano_desc)
            )
            else -> CoffeeResult(
                getString(R.string.coffee_cappuccino),
                getString(R.string.coffee_cappuccino_desc)
            )
        }
    }
    
    data class CoffeeResult(
        val name: String,
        val description: String
    )
}
