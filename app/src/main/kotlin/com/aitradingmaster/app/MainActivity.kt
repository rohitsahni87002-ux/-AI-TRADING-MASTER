package com.aitradingmaster.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TradingDashboard()
        }
    }
}

private val DarkBg = Color(0xFF101827)
private val CardBg = Color(0xFF1D293B)
private val Accent = Color(0xFF38BDF8)
private val Green = Color(0xFF22C55E)

@Composable
fun TradingDashboard() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkBg)
                .padding(16.dp)
        ) {
            Text(
                "AI TRADING MASTER",
                color = Accent,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Your Personal Trading Terminal",
                color = Color.LightGray,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "MARKET OVERVIEW",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            MarketCard("GLOBAL MARKET", "Select Market", "Waiting for data")

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "ANALYSIS TOOLS",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val tools = listOf(
                    "Live Market Data",
                    "Advanced Price Action",
                    "Market Structure (HH, HL, LH, LL)",
                    "Smart Money Concepts",
                    "Order Blocks & Fair Value Gaps",
                    "Liquidity Scanner",
                    "Supply & Demand Zones",
                    "Wyckoff & Elliott Wave",
                    "Fibonacci & Harmonic Patterns",
                    "Volume Profile & VWAP",
                    "Options Chain & OI Analysis",
                    "Option Greeks Calculator",
                    "Options Strategy Builder",
                    "AI Market Analysis",
                    "Backtesting Engine",
                    "Risk Management",
                    "Paper Trading",
                    "Trading Journal"
                )

                items(tools.size) { index ->
                    ToolCard(tools[index])
                }
            }
        }
    }
}

@Composable
fun MarketCard(
    title: String,
    subtitle: String,
    status: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardBg),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, color = Accent, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                subtitle,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(status, color = Green, fontSize = 12.sp)
        }
    }
}

@Composable
fun ToolCard(name: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardBg),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                name,
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f)
            )
            Text("›", color = Accent, fontSize = 25.sp)
        }
    }
}
