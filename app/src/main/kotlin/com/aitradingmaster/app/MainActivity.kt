package com.aitradingmaster.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
        setContent { TradingHome() }
    }
}

private val DarkBg = Color(0xFF101827)
private val CardBg = Color(0xFF1D293B)
private val Accent = Color(0xFF38BDF8)

@Composable
fun TradingHome() {
    var selected by remember { mutableStateOf("NIFTY 50") }

    val markets = listOf("NIFTY 50", "SENSEX", "BANK NIFTY")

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

    MaterialTheme {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkBg)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    "AI TRADING MASTER",
                    color = Accent,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Your Personal Trading Terminal",
                    color = Color.LightGray,
                    fontSize = 13.sp
                )
            }

            item {
                Text(
                    "MARKET OVERVIEW",
                    color = Color.White,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = CardBg
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("INDIA MARKET", color = Accent)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Select Market",
                            color = Color.White,
                            fontSize = 22.sp
                        )
                        Text(
                            "Live data connection pending",
                            color = Color.Yellow
                        )
                    }
                }
            }

            item {
                Text(
                    "INDIA MARKET DATA",
                    color = Color.White,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            items(markets) { market ->
                Button(
                    onClick = { selected = market },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selected == market)
                            Color(0xFF6B4EAA) else CardBg
                    )
                ) {
                    Text(market)
                }
            }

            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = CardBg
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(selected, color = Accent)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Demo Mode — No Live Price",
                            color = Color.White,
                            fontSize = 19.sp
                        )
                        Text(
                            "Live data connection pending",
                            color = Color.LightGray
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Data Status: DEMO",
                            color = Color.Yellow
                        )
                    }
                }
            }

            item {
                Text(
                    "ANALYSIS TOOLS",
                    color = Color.White,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            items(tools) { tool ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = CardBg
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            tool,
                            color = Color.White,
                            modifier = Modifier.weight(1f)
                        )
                        Text("›", color = Accent, fontSize = 22.sp)
                    }
                }
            }
        }
    }
}
