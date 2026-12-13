package ru.blood.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF090B10)
private val Panel = Color(0xFF151922)
private val BloodRed = Color(0xFFE53945)
private val Muted = Color(0xFF9BA4B3)
private val Snow = Color(0xFFEAF2FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BloodApp() }
    }
}

@Composable
fun BloodApp() {
    var section by remember { mutableStateOf("Главная") }
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = BloodRed,
            background = Night,
            surface = Panel,
            onBackground = Snow,
            onSurface = Snow
        )
    ) {
        Scaffold(
            containerColor = Night,
            bottomBar = {
                NavigationBar(containerColor = Panel, contentColor = Snow) {
                    val tabs = listOf(
                        "Главная" to Icons.Default.Home,
                        "Игроки" to Icons.Default.PersonSearch,
                        "Танки" to Icons.Default.LocalShipping,
                        "Бои" to Icons.Default.SportsEsports,
                        "Ещё" to Icons.Default.GridView
                    )
                    tabs.forEach { (name, icon) ->
                        NavigationBarItem(
                            selected = section == name,
                            onClick = { section = name },
                            icon = { Icon(icon, contentDescription = name) },
                            label = { Text(name, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = BloodRed,
                                selectedTextColor = Snow,
                                indicatorColor = BloodRed.copy(alpha = .16f),
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            when (section) {
                "Главная" -> HomeScreen(Modifier.padding(padding), onOpen = { section = it })
                "Игроки" -> PlayersScreen(Modifier.padding(padding))
                "Танки" -> TanksScreen(Modifier.padding(padding))
                "Бои" -> BattlesScreen(Modifier.padding(padding))
                "Броня" -> InfoScreen("Броня", "Раздел брони подготовлен. Подключение достоверных игровых характеристик — следующий этап.")
                "Карты" -> InfoScreen("Карты", "Тактические карты и заметки по позициям появятся в следующих обновлениях.")
                "Новости" -> InfoScreen("Новости", "Здесь будет лента обновлений Tanks Blitz и новостей BLOOD.")
                "Сравнение" -> InfoScreen("Сравнение танков", "Выбери две машины, чтобы сравнить характеристики. Каталог данных подключим отдельно.")
                "Реплеи" -> InfoScreen("Реплеи", "Можно будет добавлять файлы повторов и хранить ссылки на лучшие бои. Сам проигрыватель зависит от формата клиента игры.")
                else -> MoreScreen(Modifier.padding(padding), onOpen = { section = it })
            }
        }
        UpdateNotice()
    }
}

@Composable
private fun HomeScreen(modifier: Modifier, onOpen: (String) -> Unit) {
    LazyColumn(
        modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 18.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("B L O O D", color = BloodRed, fontSize = 27.sp, fontWeight = FontWeight.Black, letterSpacing = 4.sp)
                    Text("TANKS BLITZ COMPANION", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
                }
                Text("❄  🎄  ❄", fontSize = 20.sp)
            }
        }
        item {
            Box(
                Modifier.fillMaxWidth()
                    .background(Brush.linearGradient(listOf(Color(0xFF4A101C), Color(0xFF1A1724), Color(0xFF101A29))), RoundedCornerShape(24.dp))
                    .padding(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("❄  ЗИМНИЙ СЕЗОН  ❄", color = Color(0xFFFFC5C9), fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text("Твой блиц." + "\n" + "Твои правила.", color = Snow, fontSize = 30.sp, lineHeight = 34.sp, fontWeight = FontWeight.ExtraBold)
                    Text("Статистика, техника и разбор боёв — в одном месте.", color = Color(0xFFD4D8E0), fontSize = 13.sp)
                    Button(onClick = { onOpen("Игроки") }, colors = ButtonDefaults.buttonColors(containerColor = BloodRed)) {
                        Text("Найти игрока", fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(6.dp))
                        Icon(Icons.Default.ArrowForward, null, modifier = Modifier.size(16.dp))
                    }
                    Text("✦  Снежная тема BLOOD  ✦", color = Color(0xFFFFD9A6), fontSize = 10.sp)
                }
            }
        }
        item { SectionTitle("БЫСТРЫЙ ДОСТУП", "Все инструменты под рукой") }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                FeatureCard("Игроки", "Поиск профиля и статистика", "♟", onOpen)
                FeatureCard("Танки", "Каталог техники и характеристики", "⚙", onOpen)
                FeatureCard("Сравнение", "Сравни две машины", "⚔", onOpen)
                FeatureCard("Броня", "Защита корпуса и башни", "🛡", onOpen)
                FeatureCard("Реплеи", "Твои лучшие бои", "▶", onOpen)
                FeatureCard("Карты", "Тактика и позиции", "🗺", onOpen)
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("ВАЖНО", color = BloodRed, fontWeight = FontWeight.Bold, fontSize = 11.sp, letterSpacing = 1.5.sp)
                    Text("Сейчас это первая версия интерфейса. Показатели игроков и танков не подделываются: реальные данные появятся после подключения проверенного источника.", color = Muted, fontSize = 12.sp)
                }
            }
        }
        item { Text("BLOOD • независимый фан-проект", color = Muted, fontSize = 10.sp, modifier = Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center) }
    }
}

@Composable
private fun SectionTitle(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(title, color = BloodRed, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.8.sp)
        Text(subtitle, color = Snow, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun FeatureCard(title: String, subtitle: String, symbol: String, onOpen: (String) -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp))
            .clickable { onOpen(title) }.padding(15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(44.dp).background(BloodRed.copy(alpha = .13f), RoundedCornerShape(13.dp)), contentAlignment = Alignment.Center) {
            Text(symbol, fontSize = 21.sp)
        }
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(title, color = Snow, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(subtitle, color = Muted, fontSize = 11.sp)
        }
        Icon(Icons.Default.ChevronRight, null, tint = Muted)
    }
}

@Composable
private fun PlayersScreen(modifier: Modifier) {
    var nickname by remember { mutableStateOf("") }
    var searched by remember { mutableStateOf(false) }
    Column(modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        ScreenHeading("Игроки", "Найди профиль по игровому нику")
        OutlinedTextField(
            value = nickname, onValueChange = { nickname = it; searched = false },
            modifier = Modifier.fillMaxWidth(), singleLine = true,
            label = { Text("Игровой ник") },
            trailingIcon = { Icon(Icons.Default.Search, null) },
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BloodRed, focusedLabelColor = BloodRed)
        )
        Button(onClick = { searched = nickname.isNotBlank() }, enabled = nickname.isNotBlank(), colors = ButtonDefaults.buttonColors(containerColor = BloodRed)) {
            Text("Искать игрока")
        }
        if (searched) {
            InfoPanel("Поиск: $nickname", "Для настоящего профиля нужен доступ к официальному или разрешённому API статистики. Сейчас поиск не возвращает выдуманные цифры.")
        } else {
            InfoPanel("Профиль игрока", "Здесь будут бои, процент побед, средний урон, техника и динамика прогресса.")
        }
    }
}

@Composable
private fun TanksScreen(modifier: Modifier) {
    val sample = listOf("ИС-7" to "СССР • X уровень", "Объект 268" to "СССР • X уровень", "Leopard 1" to "Германия • X уровень", "T-100 LT" to "СССР • X уровень", "FV4005" to "Британия • X уровень")
    var query by remember { mutableStateOf("") }
    Column(modifier.fillMaxSize().padding(18.dp)) {
        ScreenHeading("Техника", "Каталог танков")
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = query, onValueChange = { query = it }, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text("Поиск танка") })
        Spacer(Modifier.height(12.dp))
        Text("Примеры техники • демонстрационный список", color = Muted, fontSize = 11.sp)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(9.dp), contentPadding = PaddingValues(vertical = 12.dp)) {
            items(sample.filter { it.first.contains(query, true) }) { (name, desc) ->
                Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocalShipping, null, tint = BloodRed)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(name, color = Snow, fontWeight = FontWeight.Bold)
                        Text(desc, color = Muted, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun BattlesScreen(modifier: Modifier) {
    Column(modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ScreenHeading("Бои", "Инструменты после сражения")
        FeatureCard("Реплеи", "Список и разбор повторов", "▶") { }
        FeatureCard("Карты", "Тактические схемы", "🗺") { }
        FeatureCard("Сессия", "Средний урон и динамика", "📊") { }
        InfoPanel("Поддержка реплеев", "Файл реплея Tanks Blitz — это сценарий боя, а не видео. Для полноценного разбора понадобится отдельный совместимый парсер.")
    }
}

@Composable
private fun MoreScreen(modifier: Modifier, onOpen: (String) -> Unit) {
    Column(modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        ScreenHeading("Ещё", "Разделы BLOOD")
        listOf("Броня", "Карты", "Новости", "Сравнение").forEach { title ->
            FeatureCard(title, "Открыть раздел", "✦", onOpen)
        }
        InfoPanel("О проекте", "BLOOD — независимое приложение для сообщества Tanks Blitz.")
    }
}

@Composable
private fun InfoScreen(title: String, message: String) {
    Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        ScreenHeading(title, "BLOOD • зимнее обновление")
        InfoPanel(title, message)
    }
}

@Composable
private fun ScreenHeading(title: String, subtitle: String) {
    Text("B L O O D", color = BloodRed, fontWeight = FontWeight.Black, letterSpacing = 3.sp, fontSize = 12.sp)
    Text(title, color = Snow, fontWeight = FontWeight.ExtraBold, fontSize = 28.sp)
    Text(subtitle, color = Muted, fontSize = 13.sp)
}

@Composable
private fun InfoPanel(title: String, body: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.fillMaxWidth().padding(17.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, color = Snow, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(body, color = Muted, fontSize = 13.sp, lineHeight = 19.sp)
        }
    }
}
