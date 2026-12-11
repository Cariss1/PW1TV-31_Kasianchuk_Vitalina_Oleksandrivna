package ua.kpi.biogas_monitor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ua.kpi.biogas_monitor.PracticalLesson
import ua.kpi.biogas_monitor.composables.AdvancedBiogasScreen
import ua.kpi.biogas_monitor.composables.AdvancedLoginScreen
import ua.kpi.biogas_monitor.composables.BiogasMonitorLevel3
import ua.kpi.biogas_monitor.composables.BiogasProcessScreen
import ua.kpi.biogas_monitor.ui.theme.BiogasMonitorAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BiogasMonitorAppTheme {
                // Стан поточного обраного практичного заняття
                var currentLesson by remember { mutableStateOf(PracticalLesson.PZ_1) }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        // Панель перемикання між практичними заняттями 1-4
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            PracticalLesson.entries.forEach { lesson ->
                                Button(
                                    onClick = { currentLesson = lesson },
                                    enabled = currentLesson != lesson,
                                    contentPadding = PaddingValues(horizontal = 4.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(text = lesson.title, fontSize = 11.sp, maxLines = 1)
                                }
                            }
                        }

                        HorizontalDivider()

                        // Відображення відповідного екрану залежно від вибору
                        when (currentLesson) {
                            PracticalLesson.PZ_1 -> BiogasMonitorLevel3()
                            PracticalLesson.PZ_2 -> AdvancedBiogasScreen()
                            PracticalLesson.PZ_3 -> BiogasProcessScreen()
                            PracticalLesson.PZ_4 -> AdvancedLoginScreen()
                        }
                    }
                }
            }
        }
    }
}