package com.vaynex.vpn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF080E1C)
private val Blue = Color(0xFF12B9FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VaynexApp()
        }
    }
}

@Composable
fun VaynexApp() {
    var connected by remember { mutableStateOf(false) }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Navy)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.Security,
                    contentDescription = null,
                    tint = Blue,
                    modifier = Modifier.size(34.dp)
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    "VAYNEX",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                "SECURE YOUR INTERNET",
                color = Color.LightGray,
                fontSize = 12.sp
            )

            Spacer(Modifier.height(65.dp))

            Box(
                modifier = Modifier
                    .size(180.dp)
                    .background(Color(0xFF10243B), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.PowerSettingsNew,
                    contentDescription = "Connect",
                    tint = Blue,
                    modifier = Modifier.size(100.dp)
                )
            }

            Spacer(Modifier.height(24.dp))

            Text(
                if (connected) "CONNECTED" else "DISCONNECTED",
                color = if (connected) Color.Green else Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = { connected = !connected },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Blue,
                    contentColor = Navy
                ),
                modifier = Modifier.fillMaxWidth().height(55.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    if (connected) "DISCONNECT" else "CONNECT",
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(35.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF14243B), RoundedCornerShape(14.dp))
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("🇩🇪", fontSize = 28.sp)
                Spacer(Modifier.width(14.dp))
                Column {
                    Text("Germany", color = Color.White, fontWeight = FontWeight.Bold)
                    Text("Server 01", color = Color.LightGray, fontSize = 12.sp)
                }
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.ChevronRight, null, tint = Blue)
            }

            Spacer(Modifier.weight(1f))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF14243B), RoundedCornerShape(12.dp))
                    .padding(18.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("ADVERTISEMENT", color = Blue, fontSize = 11.sp)
                    Text("Your Ad Here", color = Color.White)
                }
            }

            Spacer(Modifier.height(12.dp))
            Text("VAYNEX VPN  •  Version 0.1.0",
                color = Color.Gray, fontSize = 11.sp)
        }
    }
}
