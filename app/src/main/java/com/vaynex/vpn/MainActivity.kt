
package com.vaynex.vpn

import android.app.Activity
import android.content.Intent
import android.net.VpnService
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF080E1C)
private val Blue = Color(0xFF12B9FF)
private val CardColor = Color(0xFF142943)
private val Muted = Color(0xFF91A9C5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { VaynexApp() }
    }
}

@Composable
fun VaynexApp() {
    val context = LocalContext.current
    var connecting by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("آماده اتصال") }

    fun startVpn() {
        val intent = Intent(context, VaynexVpnService::class.java).apply {
            action = VaynexVpnService.ACTION_START
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
        connecting = true
        status = "درخواست اتصال ارسال شد"
    }

    val vpnPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            startVpn()
        } else {
            status = "مجوز VPN صادر نشد"
        }
    }

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
        MaterialTheme {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Navy, Color(0xFF0B1930), Navy)
                        )
                    )
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(35.dp))

                Icon(
                    Icons.Default.Security,
                    contentDescription = null,
                    tint = Blue,
                    modifier = Modifier.size(58.dp)
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    "VAYNEX",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Text(
                    "SECURE CONNECTION",
                    color = Muted,
                    fontSize = 10.sp
                )

                Spacer(Modifier.height(55.dp))

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = CardColor,
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "سرور آلمان",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Germany  •  VMess",
                            color = Muted,
                            fontSize = 13.sp
                        )
                        Spacer(Modifier.height(20.dp))
                        Text(
                            status,
                            color = Blue,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(Modifier.height(30.dp))

                Button(
                    onClick = {
                        if (connecting) {
                            val intent = Intent(
                                context,
                                VaynexVpnService::class.java
                            ).apply {
                                action = VaynexVpnService.ACTION_STOP
                            }
                            context.startService(intent)
                            connecting = false
                            status = "اتصال قطع شد"
                        } else {
                            val permission = VpnService.prepare(context)
                            if (permission != null) {
                                vpnPermissionLauncher.launch(permission)
                            } else {
                                startVpn()
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (connecting) Color(0xFFE05252) else Blue,
                        contentColor = Navy
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        if (connecting) "قطع اتصال" else "اتصال به VPN",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(Modifier.height(30.dp))

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = CardColor,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("ویژگی‌های VAYNEX", color = Color.White,
                            fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(12.dp))
                        Text("• اتصال با یک لمس", color = Muted)
                        Text("• سرور VMess", color = Muted)
                        Text("• رابط کاربری فارسی", color = Muted)
                        Text("• نسخه رایگان", color = Muted)
                    }
                }

                Spacer(Modifier.weight(1f))

                Text(
                    "VAYNEX VPN  •  Secure & Simple",
                    color = Muted,
                    fontSize = 10.sp
                )
            }
        }
    }
}
