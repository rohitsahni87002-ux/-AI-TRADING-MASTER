package com.aitradingmaster.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TradingHome()
        }
    }
}

private val DarkBg = Color(0xFF101827)
private val CardBg = Color(0xFF1D293B)
private val Accent = Color(0xFF38BDF8)
private val Green = Color(0xFF22C55E)

@Composable
fun TradingHome() {
    var selected by remember { mutableStateOf("NIFTY 50") }

    val markets = listOf(
        "NIFTY 50",
        "SENSEX",
        "BANK NIFTY"
    )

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
                SectionTitle("MARKET OVERVIEW")

                MarketCard(
                    "INDIA MARKET",
                    selected,
                    "Live data connection pending"
                )
            }

            item {
                SectionTitle("SELECT MARKET")
            }

            items(markets) { market ->
                Button(
                    onClick = { selected = market },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            if (selected == market) Accent
                            else CardBg
                    )
                ) {
                    Text(
                        market,
                        color = Color.White
                    )
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = CardBg
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(
                        Modifier.padding(16.dp)
                    ) {
                        Text(
                            selected,
                            color = Accent,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            "No Live Price Available",
                            color = Color.White,
                            fontSize = 20.sp
                        )

                        Text(
                            "Data Status: DEMO",
                            color = Color.Yellow
                        )
                    }
                }
            }

            item {
                SectionTitle("MARKET CHART")

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = CardBg
                    )
                ) {
                    Column(
                        Modifier.padding(16.dp)
                    ) {
                        Text(
                            selected + " Chart",
                            color = Accent,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(12.dp))

                        MarketChart()

                        Text(
                            "Illustrative sample — not live market data",
                            color = Color.Yellow,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            item {
                SectionTitle("ANALYSIS TOOLS")
            }

            items(tools) { tool ->
                ToolCard(tool)
            }

            item {
                Text(
                    "AI TRADING MASTER | Version 1.0",
                    color = Color.LightGray,
                    fontSize = 11.sp,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        title,
        color = Color.White,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun MarketCard(
    title: String,
    subtitle: String,
    status: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = CardBg
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            Modifier.padding(16.dp)
        ) {
            Text(title, color = Accent)
            Spacer(Modifier.height(8.dp))
            Text(
                subtitle,
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
            Text(status, color = Green, fontSize = 12.sp)
        }
    }
}

@Composable
fun MarketChart() {
    val values = listOf(
        0.65f, 0.72f, 0.58f, 0.68f,
        0.48f, 0.55f, 0.40f, 0.50f,
        0.35f, 0.45f, 0.30f, 0.38f,
        0.22f, 0.32f, 0.18f
    )

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
    ) {
        val spacing = size.width / (values.size - 1)

        for (i in 1..3) {
            val y = size.height * i / 4

            drawLine(
                color = Color.Gray.copy(alpha = 0.35f),
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = 1.dp.toPx()
            )
        }

        val path = Path()

        values.forEachIndexed { index, value ->
            val point = Offset(
                x = index * spacing,
                y = value * size.height
            )

            if (index == 0) {
                path.moveTo(point.x, point.y)
            } else {
                path.lineTo(point.x, point.y)
            }
        }

        drawPath(
            path = path,
            color = Accent,
            style = Stroke(
                width = 3.dp.toPx(),
                cap = StrokeCap.Round
            )
        )
    }
}

@Composable
fun ToolCard(name: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = CardBg
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                name,
                color = Color.White,
                fontSize = 14.sp,
                modifier = Modifier.weight(1f)
            )

            Text(
                "›",
                color = Accent,
                fontSize = 23.sp
            )
        }
    }
}
