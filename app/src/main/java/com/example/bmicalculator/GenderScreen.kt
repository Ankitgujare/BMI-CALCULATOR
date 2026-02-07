package com.example.bmicalculator

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bmicalculator.components.GreenButton

@Composable
fun GenderScreen(onContinue: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "BMI Calculator",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )


        Spacer(Modifier.height(24.dp))

        Text(
            text = "Please choose your gender",
            fontSize = 16.sp
        )

        Spacer(Modifier.height(24.dp))

        GenderCard(
            text = "Male",
            image = R.drawable.male_avatar,
            selected = true
        )

        Spacer(Modifier.height(16.dp))

        GenderCard(
            text = "Female",
            image = R.drawable.female_avatar,
            selected = false
        )

        Spacer(Modifier.weight(1f))

        GreenButton(text = "Continue", onClick = onContinue)
    }
}



@Composable
fun GenderCard(
    text: String,
    image: Int,
    selected: Boolean
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) Color(0xFFEAF6E4) else Color(0xFFF8F4EC)
        ),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(image),
                contentDescription = null,
                modifier = Modifier.size(64.dp)
            )
            Spacer(Modifier.width(16.dp))
            Text(text, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}
@Preview(showSystemUi = true)
@Composable
fun screenPreview(){
GenderScreen(onContinue = { })
}