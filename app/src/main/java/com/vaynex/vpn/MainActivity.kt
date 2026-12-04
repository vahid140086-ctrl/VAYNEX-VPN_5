package com.vaynex.vpn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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
    var showInfo by remember { mutableStateOf(false) }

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
                    .padding(horizontal = 20.dp)
            ) {
                Spacer(Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(
                                Color(0xFF123A5B),
                                RoundedCornerShape(15.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.Security,
                            contentDescription = null,
                            tint = Blue,
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    Spacer(Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "VAYNEX",
                            color = Color.White,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            "SECURE CONNECTION",
                            color = Muted,
                            fontSize = 9.sp
                        )
                    }

                    Surface(
                        color = Color(0xFF153C36),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text(
                            "نسخه رایگان",
                            color = Color(0xFF55E0AE),
                            modifier = Modifier.padding(
                                horizontal = 12.dp,
                                vertical = 7.dp
                            ),
                            fontSize = 11.sp
                        )
                    }
                }

                Spacer(Modifier.height(35.dp))

                Text(
                    "به دنیای اینترنت آزاد خوش آمدید",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    "اتصال امن و آسان، فقط با یک لمس",
                    color = Muted,
                    fontSize = 13.sp
                )

                Spacer(Modifier.height(30.dp))

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(190.dp)
                            .border(
                                1.dp,
                                Blue.copy(alpha = 0.18f),
                                CircleShape
                            )
                            .padding(13.dp)
                            .border(
                                2.dp,
                                Blue.copy(alpha = 0.55f),
                                CircleShape
                            )
                            .padding(13.dp)
                            .background(
                                Brush.radialGradient(
                                    listOf(
                                        Color(0xFF16466C),
                                        Color(0xFF10243B)
                                    )
                                ),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.PowerSettingsNew,
                            contentDescription = null,
                            tint = Blue,
                            modifier = Modifier.size(75.dp)
                        )
                    }
                }

                Spacer(Modifier.height(18.dp))

                Text(
                    "آماده اتصال",
                    color = Blue,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Text(
                    "برای شروع اتصال، دکمه زیر را انتخاب کنید",
                    color = Muted,
                    fontSize = 11.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(Modifier.height(20.dp))

                Button(
                    onClick = { showInfo = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Blue,
                        contentColor = Navy
                    ),
                    shape = RoundedCornerShape(15.dp)
                ) {
                    Text(
                        "اتصال به VPN",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(Modifier.height(24.dp))

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = CardColor,
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "موقعیت سرور",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                "سرور منتخب",
                                color = Blue,
                                fontSize = 11.sp
                            )
                        }

                        Spacer(Modifier.height(16.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("🇩🇪", fontSize = 34.sp)

                            Spacer(Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "آلمان | Germany",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                                Text(
                                    "سرور شماره ۱",
                                    color = Muted,
                                    fontSize = 11.sp
                                )
                            }

                            Icon(
                                Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = Color(0xFF39D6A0)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(15.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    FeatureCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.Security,
                        title = "اتصال امن",
                        subtitle = "رمزگذاری ارتباط"
                    )

                    FeatureCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.Speed,
                        title = "سرعت مناسب",
                        subtitle = "ارتباط پایدار"
                    )
                }

                Spacer(Modifier.height(15.dp))

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFF10243B),
                    shape = RoundedCornerShape(15.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "فضای تبلیغات",
                            color = Blue,
                            fontSize = 11.sp
                        )
                        Spacer(Modifier.height(5.dp))
                        Text(
                            "VAYNEX Advertisement",
                            color = Color.White,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            "استفاده رایگان با پشتیبانی تبلیغات",
                            color = Muted,
                            fontSize = 10.sp
                        )
                    }
                }

                Spacer(Modifier.weight(1f))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    BottomItem(Icons.Default.Home, "خانه", true)
                    BottomItem(Icons.Default.Public, "سرورها", false)
                    BottomItem(Icons.Default.Settings, "تنظیمات", false)
                }
            }

            if (showInfo) {
                AlertDialog(
                    onDismissRequest = { showInfo = false },
                    containerColor = CardColor,
                    title = {
                        Text(
                            "VAYNEX VPN",
                            color = Color.White
                        )
                    },
                    text = {
                        Text(
                            "موتور اتصال واقعی هنوز در حال پیاده‌سازی است. در نسخه بعدی اتصال VMess فعال خواهد شد.",
                            color = Muted
                        )
                    },
                    confirmButton = {
                        TextButton(onClick = { showInfo = false }) {
                            Text("متوجه شدم", color = Blue)
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun FeatureCard(
    modifier: Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String
) {
    Surface(
        modifier = modifier,
        color = CardColor,
        shape = RoundedCornerShape(15.dp)
    ) {
        Column(
            modifier = Modifier.padding(13.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, null, tint = Blue, modifier = Modifier.size(25.dp))
            Spacer(Modifier.height(7.dp))
            Text(title, color = Color.White, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
fun BottomItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    selected: Boolean
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            icon,
            contentDescription = null,
            tint = if (selected) Blue else Muted
        )
        Text(
            title,
            color = if (selected) Blue else Muted,
            fontSize = 10.sp
        )
    }
}
