package com.example.bmicalculator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bmicalculator.components.GreenButton

@Composable
fun InputScreen(onCalculate: () -> Unit) {

    // ✅ STATE
    var weight by remember { mutableStateOf(65) }
    var age by remember { mutableStateOf(26) }
    var height by remember { mutableStateOf(170) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Please Modify the values",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            ValueCard(
                title = "Weight (kg)",
                value = weight,
                onIncrement = { weight++ },
                onDecrement = { if (weight > 1) weight-- }
            )

            ValueCard(
                title = "Age",
                value = age,
                onIncrement = { age++ },
                onDecrement = { if (age > 1) age-- }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        HeightCard(
            height = height,
            onIncrement = { height++ },
            onDecrement = { if (height > 50) height-- }
        )

        Spacer(modifier = Modifier.weight(1f))

        GreenButton(
            text = "Calculate",
            onClick = onCalculate
        )
    }
}

@Composable
fun ValueCard(
    title: String,
    value: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    Card(
        modifier = Modifier
            .height(150.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F4EC))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(title, fontSize = 14.sp)
            Text(
                text = value.toString(),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )

            Row {
                IconButton(onClick = onDecrement) {
                    Text("-")
                }
                IconButton(onClick = onIncrement) {
                    Text("+")
                }
            }
        }
    }
}

@Composable
fun HeightCard(
    height: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F4EC))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Height (cm)")
            Text(
                text = height.toString(),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )

            Row {
                IconButton(onClick = onDecrement) {
                    Text("-")
                }
                IconButton(onClick = onIncrement) {
                    Text("+")
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun InputScreenPreview() {
    InputScreen(onCalculate = {})
}
