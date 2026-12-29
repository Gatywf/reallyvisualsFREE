package com.reallyvisuals.free

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF07110D)
private val Panel = Color(0xFF102019)
private val Lime = Color(0xFF9BFF75)
private val Muted = Color(0xFFA8B8AE)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ReallyVisualsApp() }
    }
}

@Composable
fun ReallyVisualsApp() {
    var status by remember { mutableStateOf("Сборка ещё не установлена") }
    var ram by remember { mutableStateOf(2304f) }
    var renderDistance by remember { mutableStateOf(6f) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Night,
            surface = Panel,
            primary = Lime,
            onPrimary = Night,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xFF10251A), Night)))
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("REALLY VISUALS", fontSize = 27.sp, fontWeight = FontWeight.Black, color = Lime)
            Text("FREE EDITION  •  ANDROID", color = Muted, fontSize = 12.sp)
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("MINECRAFT JAVA", fontSize = 13.sp, color = Muted)
                    Text("1.21.4", fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    Text("Fabric profile • Performance preset", color = Muted)
                    Text(status, color = Lime, fontSize = 13.sp)
                }
            }
            Button(
                onClick = { status = "Установщик будет подключён на следующем этапе разработки" },
                modifier = Modifier.fillMaxWidth().height(58.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Lime),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("УСТАНОВИТЬ СБОРКУ", fontWeight = FontWeight.Bold, color = Night)
            }
            OutlinedButton(
                onClick = { status = "Для запуска потребуется подключить игровой движок и авторизацию" },
                modifier = Modifier.fillMaxWidth().height(58.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("ИГРАТЬ")
            }
            Text("БЫСТРЫЕ НАСТРОЙКИ", color = Lime, fontWeight = FontWeight.Bold)
            SettingPanel("Оперативная память", "${ram.toInt()} МБ") {
                Slider(value = ram, onValueChange = { ram = it }, valueRange = 1536f..3072f, steps = 5)
            }
            SettingPanel("Дальность прорисовки", "${renderDistance.toInt()} чанков") {
                Slider(value = renderDistance, onValueChange = { renderDistance = it }, valueRange = 4f..10f, steps = 5)
            }
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("ПРОФИЛЬ BALANCED", color = Lime, fontWeight = FontWeight.Bold)
                    Text("Sodium • Lithium • FerriteCore • ImmediatelyFast", color = Color.White)
                    Text("Шейдеры выключены по умолчанию для более стабильной работы.", color = Muted, fontSize = 12.sp)
                }
            }
            Text(
                "Прототип интерфейса 0.1.0. Игровой движок, Microsoft-авторизация и загрузчик файлов пока не подключены.",
                color = Muted, fontSize = 11.sp
            )
        }
    }
}

@Composable
private fun SettingPanel(title: String, value: String, content: @Composable ColumnScope.() -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(value, color = Lime)
            }
            content()
        }
    }
}
