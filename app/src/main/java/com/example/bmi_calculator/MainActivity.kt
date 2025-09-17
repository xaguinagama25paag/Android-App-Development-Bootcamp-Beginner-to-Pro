package com.example.bmi_calculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val resultText: TextView = findViewById(R.id.textView)
        resultText.text = ""
        val age: EditText = findViewById(R.id.age)
        val calcu: Button = findViewById(R.id.button)
        val feet: EditText = findViewById(R.id.feet)
        val inches: EditText = findViewById(R.id.inches)
        val weight: EditText = findViewById(R.id.weight)
        val male: RadioButton = findViewById(R.id.male)
        val female: RadioButton = findViewById(R.id.female)


        // textResult.text = "a"
        calcu.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View) {
                val i1 : Double = weight.text.toString().toDouble()
                val i2 : Double = (feet.text.toString().toDouble())*12+inches.text.toString().toDouble()
                val i3 : Double = (i1/i2)
                resultText.text = (703*i3).toString()
            }
        })

        Toast.makeText(this,age.text,Toast.LENGTH_LONG).show();
    }
    private class calculate()

}
