package com.example.lab02

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.EditText
import android.widget.Button
import android.widget.TextView

class BillCalculatorActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Use the correct layout for bill calculator screen
        setContentView(R.layout.activity_bill_calculator)

        // Correct way to find views
        val etUnits = findViewById<EditText>(R.id.etUnits)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvBill = findViewById<TextView>(R.id.tvBill)

        btnCalculate.setOnClickListener {
            val unitsText = etUnits.text.toString()

            if (unitsText.isEmpty()) {
                Toast.makeText(this, "Please enter units", Toast.LENGTH_SHORT).show()
            } else {
                val units = unitsText.toInt()
                val billAmount = calculateBill(units)
                tvBill.text = "Electricity Bill: Rs. $billAmount"
            }
        }
    }

    private fun calculateBill(units: Int): Double {
        return when {
            units <= 100 -> units * 5.0
            units <= 200 -> (100 * 5) + (units - 100) * 7.0
            else -> (100 * 5) + (100 * 7) + (units - 200) * 10.0
        }
    }
}
