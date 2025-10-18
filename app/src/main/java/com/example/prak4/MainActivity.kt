package com.example.prak4

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.prak4.databinding.ActivityMainBinding
import android.widget.Button
import android.widget.Toast
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    var memoryValue: Double? = null  // for MS/MR/MC

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val expression = binding.expression
        val result = binding.result

        val btnClear = binding.btnClear
        val btnParenthese1 = binding.btnParenthese1
        val btnParentheses2 = binding.btnParentheses2
        val btnPercent = binding.btnPercent
        val btnPlus = binding.btnPlus
        val btnMinus = binding.btnMinus
        val btnMultiply = binding.btnMultiply
        val btnDivide = binding.btnDivide
        val btnDot = binding.btnDot
        val btnEquals = binding.btnEquals
        val btnBackspace = binding.btnBackspace

        val btn0 = binding.btn0
        val btn1 = binding.btn1
        val btn2 = binding.btn2
        val btn3 = binding.btn3
        val btn4 = binding.btn4
        val btn5 = binding.btn5
        val btn6 = binding.btn6
        val btn7 = binding.btn7
        val btn8 = binding.btn8
        val btn9 = binding.btn9

        val btnMS = binding.btnMS // saves the result
        val btnMR = binding.btnMR // retrieves the result
        val btnMC = binding.btnMC // clears the saved result

        btnClear.setOnClickListener {
            expression.text = ""
            result.text = "0"
        }

        btnParenthese1.setOnClickListener { expression.append("(") }
        btnParentheses2.setOnClickListener { expression.append(")") }
        btnPercent.setOnClickListener { expression.append("%") }
        btnPlus.setOnClickListener { expression.append("+") }
        btnMinus.setOnClickListener { expression.append("-") }
        btnMultiply.setOnClickListener { expression.append("*") }
        btnDivide.setOnClickListener { expression.append("/") }
        btnDot.setOnClickListener { expression.append(".") }

        btnBackspace.setOnClickListener {
            val currentText = expression.text.toString()
            if (currentText.isNotEmpty()) {
                expression.text = currentText.substring(0, currentText.length - 1)
            }
        }
        val numericButtons = listOf(btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9)
        for (btn in numericButtons) {
            btn.setOnClickListener {
                val button = it as Button
                expression.append(button.text)
            }
        }
        btnEquals.setOnClickListener {
            val expr = expression.text.toString()
                .replace("×", "*")
                .replace("÷", "/")
                .replace("%", "/100")


            try {
                val expressionBuilder = ExpressionBuilder(expr).build()
                val evalResult = expressionBuilder.evaluate()
                result.text = evalResult.toString()
//                expression.text = result.text
            } catch (e: Exception) {
                result.text = "Error"
            }
        }

        // Memory functions
        btnMS.setOnClickListener {
            memoryValue = result.text.toString().toDoubleOrNull()
            Toast.makeText(this, "Saved to memory", Toast.LENGTH_SHORT).show()
        }

        btnMR.setOnClickListener {
            memoryValue?.let {
                expression.append(it.toString())
            }
        }

        btnMC.setOnClickListener {
            memoryValue = null
            Toast.makeText(this, "Cleared from memory", Toast.LENGTH_SHORT).show()
        }

    }
}