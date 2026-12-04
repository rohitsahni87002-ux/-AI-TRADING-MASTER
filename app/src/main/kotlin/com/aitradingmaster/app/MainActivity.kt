package com.aitradingmaster.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MarketScreen() }
    }
}

@Composable
fun MarketScreen() {
    var selected by remember { mutableStateOf("NIFTY 50") }
    val symbols = listOf("NIFTY 50", "SENSEX", "BANK NIFTY")

    MaterialTheme {
        Column(
            Modifier.fillMaxSize()
                .background(Color(0xFF101827))
                .padding(16.dp)
        ) {
            Text(
                "AI TRADING MASTER",
                color = Color(0xFF38BDF8),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(20.dp))
            Text("INDIA MARKET DATA",
                color = Color.White, fontSize = 18.sp)

            Spacer(Modifier.height(12.dp))

            symbols.forEach { symbol ->
                Button(
                    onClick = { selected = symbol },
                    modifier = Modifier.fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text(symbol)
                }
            }

            Spacer(Modifier.height(16.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1D293B)
                ),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text(selected, color = Color(0xFF38BDF8))
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Demo Mode — No Live Price",
                        color = Color.White,
                        fontSize = 20.sp
                    )
                    Text(
                        "Live data connection pending",
                        color = Color.LightGray
                    )
                }
            }

            Spacer(Modifier.height(16.dp))
            Text(
                "Data status: DEMO",
                color = Color.Yellow
            )
            Text(
                "This screen does not provide trading signals.",
                color = Color.LightGray,
                fontSize = 12.sp
            )
        }
    }
}
