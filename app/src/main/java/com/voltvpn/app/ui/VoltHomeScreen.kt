package com.voltvpn.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun VoltHomeScreen() {
    val muted = Color(0xFF91A0B5)
    Scaffold(containerColor = Color(0xFF090D16)) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 22.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Bolt, null, tint = Color(0xFF75E6D0), modifier = Modifier.size(28.dp))
                Spacer(Modifier.width(8.dp))
                Text("VOLT", fontSize = 23.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                Text(" VPN", fontSize = 23.sp, color = muted)
                Spacer(Modifier.weight(1f))
                Surface(color = Color(0xFF172331), shape = CircleShape) {
                    Text("BETA", color = Color(0xFF75E6D0), modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(38.dp))
            Surface(color = Color(0xFF121A27), shape = RoundedCornerShape(28.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        Modifier.size(164.dp).background(Color(0xFF1A2B38), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(Modifier.size(132.dp).background(Color(0xFF203D48), CircleShape), contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Security, null, tint = Color(0xFF75E6D0), modifier = Modifier.size(58.dp))
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    Text("Готов к подключению", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(7.dp))
                    Text("Добавьте профиль вашего VPN-провайдера", color = muted, fontSize = 13.sp)
                    Spacer(Modifier.height(22.dp))
                    Button(
                        onClick = { },
                        enabled = false,
                        modifier = Modifier.fillMaxWidth().height(54.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(disabledContainerColor = Color(0xFF263440), disabledContentColor = muted)
                    ) { Text("ПОДКЛЮЧИТЬСЯ", fontWeight = FontWeight.Bold, letterSpacing = 1.sp) }
                    Spacer(Modifier.height(10.dp))
                    Text("Подключение станет доступно после интеграции VPN-движков", color = muted, fontSize = 11.sp)
                }
            }
            Spacer(Modifier.height(20.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                InfoTile("ПРОТОКОЛЫ", "WireGuard + Xray", Icons.Default.Security, Modifier.weight(1f))
                InfoTile("РЕЖИМ", "Авто-failover", Icons.Default.Public, Modifier.weight(1f))
            }
            Spacer(Modifier.height(18.dp))
            Surface(color = Color(0xFF121A27), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("Состояние системы", color = Color.White, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(10.dp))
                    StatusLine("VPN-движки", "Ожидают интеграции", muted)
                    StatusLine("Профиль провайдера", "Не добавлен", muted)
                    StatusLine("Резервный сервер", "Не настроен", muted)
                }
            }
            Spacer(Modifier.weight(1f))
            Text("VOLT VPN • PRIVATE CONNECTION", color = Color(0xFF607086), fontSize = 10.sp, letterSpacing = 1.4.sp)
        }
    }
}

@Composable
private fun InfoTile(title: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier) {
    Surface(modifier, color = Color(0xFF121A27), shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(15.dp)) {
            Icon(icon, null, tint = Color(0xFF75E6D0), modifier = Modifier.size(20.dp))
            Spacer(Modifier.height(10.dp))
            Text(title, color = Color(0xFF91A0B5), fontSize = 9.sp, fontWeight = FontWeight.Bold)
            Text(value, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun StatusLine(label: String, value: String, muted: Color) {
    Row(Modifier.fillMaxWidth().padding(vertical = 5.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = muted, fontSize = 12.sp)
        Text(value, color = Color(0xFFE3EAF2), fontSize = 12.sp)
    }
}
