package ua.kpi.biogas_monitor.composables

import androidx.compose.animation.core.animateIntAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

/**
 * Екран Практичного заняття №1 (просунутий рівень).
 * Відображає поточні показники біогазової установки з плавною анімацією зміни значень.
 */
@Composable
fun BiogasMonitorLevel3() {
    // Стани для зберігання показників виходу біогазу та концентрації метану
    var biogasFlow by remember { mutableIntStateOf(140) }
    var methaneShare by remember { mutableIntStateOf(60) }

    // Анімація числових значень при їх оновленні
    val animatedFlow by animateIntAsState(targetValue = biogasFlow, label = "FlowAnim")
    val animatedMethane by animateIntAsState(targetValue = methaneShare, label = "MethaneAnim")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Біогазова установка: моніторинг",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Вихід біогазу: $animatedFlow м³/год",
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Концентрація метану CH₄: $animatedMethane %",
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                // Симуляція отримання нових даних із датчиків біореактора
                biogasFlow = Random.nextInt(50, 300)
                methaneShare = Random.nextInt(52, 69)
            }
        ) {
            Text("Оновити показники")
        }
    }
}