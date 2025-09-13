package com.example.colorcard

import androidx.compose.ui.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.colorcard.ui.theme.ColorCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ColorCardTheme {
                ThreeCardsScreen()
            }
        }
    }
}

@Composable
fun ThreeCardsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .padding(8.dp)
                .size(150.dp)
                .border(2.dp, Color.Black)
        ) {
            ColorCard(Color.Red, "RED BOX")
        }

        Box(
            modifier = Modifier
                .border(2.dp, Color.Black)
                .padding(8.dp)
                .size(150.dp)
        ) {
            ColorCard(Color.Green, "GREEN BOX")
        }

        Box(
            modifier = Modifier
                .size(150.dp)
                .border(2.dp, Color.Black)
                .padding(8.dp)
        ) {
            ColorCard(Color.Blue, "BLUE BOX")
        }
    }
}

@Composable
fun ColorCard(color: Color, label: String) {
    Box (modifier = Modifier
            .fillMaxSize()
            .background(color),
        contentAlignment = Alignment.Center
    ) {
        Text(label)
    }
}