package com.example.calculadoracompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadoracompose.ui.theme.CalculadoraComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraComposeTheme {
                CalculatorScreen()
            }
        }
    }
}

@Composable
fun CalculatorScreen() {
    var display by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableStateOf("") }
    var operation by remember { mutableStateOf("") }
    var newNumber by remember { mutableStateOf(true) }

    fun onButtonClick(value: String) {
        when (value) {
            "C" -> {
                display = "0"
                firstNumber = ""
                operation = ""
                newNumber = true
            }

            "+", "-", "x", "÷" -> {
                firstNumber = display
                operation = value
                newNumber = true
            }

            "=" -> {
                val num1 = firstNumber.toDoubleOrNull()
                val num2 = display.toDoubleOrNull()

                if (num1 != null && num2 != null) {
                    val result = when (operation) {
                        "+" -> num1 + num2
                        "-" -> num1 - num2
                        "x" -> num1 * num2
                        "÷" -> if (num2 != 0.0) num1 / num2 else null
                        else -> null
                    }

                    display = if (result == null) {
                        "Erro"
                    } else if (result % 1.0 == 0.0) {
                        result.toInt().toString()
                    } else {
                        result.toString()
                    }
                }

                newNumber = true
                operation = ""
            }

            "." -> {
                if (!display.contains(".")) {
                    display += "."
                }
            }

            else -> {
                display = if (newNumber || display == "0") {
                    value
                } else {
                    display + value
                }
                newNumber = false
            }
        }
    }

    val buttons = listOf(
        listOf("C", "÷", "x", "-"),
        listOf("7", "8", "9", "+"),
        listOf("4", "5", "6", "="),
        listOf("1", "2", "3", "."),
        listOf("0")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF5F8))
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = display,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            color = Color(0xFFC2185B),
            fontSize = 56.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End
        )

        buttons.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                row.forEach { button ->
                    CalculatorButton(
                        text = button,
                        modifier = Modifier
                            .weight(1f)
                            .padding(vertical = 6.dp),
                        onClick = { onButtonClick(button) }
                    )
                }

                if (row.size == 1) {
                    Spacer(modifier = Modifier.weight(3f))
                }
            }
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val buttonColor = when (text) {
        "C" -> Color(0xFFE91E63)
        "+", "-", "x", "÷", "=" -> Color(0xFFF06292)
        else -> Color(0xFFF8BBD0)
    }

    val textColor = when (text) {
        "C", "+", "-", "x", "÷", "=" -> Color.White
        else -> Color(0xFF880E4F)
    }

    Button(
        onClick = onClick,
        modifier = modifier.height(72.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = buttonColor,
            contentColor = textColor
        )
    ) {
        Text(
            text = text,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
    }
}