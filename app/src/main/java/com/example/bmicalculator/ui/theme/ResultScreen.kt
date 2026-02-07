package com.example.bmicalculator.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bmicalculator.components.GreenButton


@Composable
fun ResultScreen(onClose: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Your BMI:",
            fontSize = 16.sp
        )

        Text(
            text = "22.5",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6FBF44)
        )

        Text(
            text = "Normal",
            color = Color(0xFF6FBF44)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Healthy weight for the height:")
        Text(text = "53.5 kg – 72.3 kg")

        Spacer(modifier = Modifier.weight(1f))

        GreenButton(
            text = "Close",
            onClick = onClose
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun ResultScreenPreview(){
    ResultScreen(onClose = {})
}