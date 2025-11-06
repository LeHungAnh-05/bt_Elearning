package com.example.whitespacedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    WhitespaceDemoApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WhitespaceDemoApp() {
    var mode by remember { mutableStateOf(WhitespaceMode.BALANCED) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Whitespace Demo",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2196F3),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            WhitespaceMode.values().forEach {
                FilterChip(
                    selected = mode == it,
                    onClick = { mode = it },
                    label = { Text(it.label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFF88F1FA)
                    )
                )
            }
        }

        Spacer(Modifier.height(0.dp))
        ContactForm(mode)
    }
}

enum class WhitespaceMode(val label: String) {
    CRAMPED("Cramped"),
    BALANCED("Balanced"),
    TOO_MUCH("Too Much"),
    RANDOM("Random")
}

data class SpacingSet(
    val header: Dp,
    val betweenFields: Dp,
    val checkbox: Dp,
    val button: Dp,
    val note: Dp
)

fun spacingForMode(mode: WhitespaceMode): SpacingSet {
    val baseUnit = 4.dp

    return when (mode) {
        WhitespaceMode.CRAMPED -> SpacingSet(
            header = baseUnit * 0,
            betweenFields = baseUnit * 0,
            checkbox = baseUnit * 0,
            button = baseUnit * 0,
            note = baseUnit * 0
        )

        WhitespaceMode.BALANCED -> SpacingSet(
            header = baseUnit * 4,
            betweenFields = baseUnit * 4,
            checkbox = baseUnit * 2,
            button = baseUnit * 2,
            note = baseUnit * 4
        )

        WhitespaceMode.TOO_MUCH -> SpacingSet(
            header = baseUnit * 10,
            betweenFields = baseUnit * 10,
            checkbox = baseUnit * 8,
            button = baseUnit * 10,
            note = baseUnit * 8
        )

        WhitespaceMode.RANDOM -> SpacingSet(
            header = Random.nextInt(4, 36).dp,
            betweenFields = Random.nextInt(4, 36).dp,
            checkbox = Random.nextInt(4, 36).dp,
            button = Random.nextInt(4, 36).dp,
            note = Random.nextInt(4, 36).dp
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactForm(mode: WhitespaceMode) {
    val spacing = remember(mode) { spacingForMode(mode) }

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        verticalArrangement = Arrangement.spacedBy(spacing.betweenFields)
    ) {
        Spacer(Modifier.height(spacing.header))
        Text("Let’s level up together", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("You can reach us anytime via hello@uxpeak.com", fontSize = 14.sp, color = Color.Gray)

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("First name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        )

        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            label = { Text("Message") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            shape = RoundedCornerShape(8.dp)
        )
    }

    Spacer(Modifier.height(spacing.checkbox))

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = { checked = it },
            colors = CheckboxDefaults.colors(checkedColor = Color(0xFF2196F3))
        )
        Text("You agree to our friendly privacy policy.", fontSize = 13.sp, color = Color.Gray)
    }

    Spacer(Modifier.height(spacing.button))
    Button(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
            .height(48.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
    ) {
        Text("Send message", color = Color.White)
    }

    Spacer(Modifier.height(spacing.note))
    Text(
        text = when (mode) {
            WhitespaceMode.CRAMPED -> "Giao diện bị ngộp, thiếu khoảng thở cho người dùng."
            WhitespaceMode.BALANCED -> "Khoảng trắng hợp lý giúp bố cục rõ ràng, dễ đọc."
            WhitespaceMode.TOO_MUCH -> "Quá nhiều khoảng trắng – tạo cảm giác trống trải."
            WhitespaceMode.RANDOM -> "Khoảng cách ngẫu nhiên khiến giao diện mất cân đối, rời rạc."
        },
        fontSize = 13.sp,
        color = Color.Gray,
        modifier = Modifier.padding(top = 4.dp, start = 8.dp, end = 8.dp)
    )
}
