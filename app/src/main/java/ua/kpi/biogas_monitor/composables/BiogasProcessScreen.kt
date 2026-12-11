package ua.kpi.biogas_monitor.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ua.kpi.biogas_monitor.R

/**
 * Структура даних для зберігання параметрів температурного режиму біореактора.
 */
data class FermentationModeData(
    val modeName: String,
    val temperature: Int,
    val gasYield: Int,
    val comment: String
)

/**
 * Головний Composable-екран Практичного заняття №3 (просунутий рівень).
 * Відображає перемикання режимів зброджування біогазової установки,
 * схему установки та інформаційну картку зі станом процесу.
 */
@Composable
fun BiogasProcessScreen() {
    // Стани для динамічного оновлення інтерфейсу при виборі режиму
    var currentMode by remember { mutableStateOf("Мезофільний") }
    var reactorTemp by remember { mutableIntStateOf(37) }
    var biogasYield by remember { mutableIntStateOf(180) }
    var statusComment by remember { mutableStateOf("Стабільне зброджування, оптимальний баланс") }

    // Головний вертикальний контейнер екрану
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Заголовок екрану
        Text(
            text = "Біогазова установка — Моніторинг процесів",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Горизонтальний рядок кнопок вибору температурного режиму ферментації
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Кнопка 1: Мезофільний режим
            FermentationModeButton(
                data = FermentationModeData(
                    modeName = "Мезофільний",
                    temperature = 37,
                    gasYield = 180,
                    comment = "Стабільне зброджування, оптимальний баланс"
                ),
                isSelected = currentMode == "Мезофільний",
                modifier = Modifier.weight(1f),
                onSelect = { selected ->
                    currentMode = selected.modeName
                    reactorTemp = selected.temperature
                    biogasYield = selected.gasYield
                    statusComment = selected.comment
                }
            )

            // Кнопка 2: Термофільний режим
            FermentationModeButton(
                data = FermentationModeData(
                    modeName = "Термофільний",
                    temperature = 55,
                    gasYield = 260,
                    comment = "Інтенсивна генерація, підвищений контроль підігріву"
                ),
                isSelected = currentMode == "Термофільний",
                modifier = Modifier.weight(1f),
                onSelect = { selected ->
                    currentMode = selected.modeName
                    reactorTemp = selected.temperature
                    biogasYield = selected.gasYield
                    statusComment = selected.comment
                }
            )

            // Кнопка 3: Психрофільний режим
            FermentationModeButton(
                data = FermentationModeData(
                    modeName = "Психрофільний",
                    temperature = 20,
                    gasYield = 75,
                    comment = "Знижена продуктивність, мінімальні витрати тепла"
                ),
                isSelected = currentMode == "Психрофільний",
                modifier = Modifier.weight(1f),
                onSelect = { selected ->
                    currentMode = selected.modeName
                    reactorTemp = selected.temperature
                    biogasYield = selected.gasYield
                    statusComment = selected.comment
                }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Зображення схеми біогазової установки з ресурсів drawable
        Image(
            painter = painterResource(id = R.drawable.biogas_plant),
            contentDescription = "Схема біогазової установки",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .height(180.dp)
                .fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Окрема Composable-картка з детальними параметрами процесу
        BiogasInfoCard(
            mode = currentMode,
            temperature = reactorTemp,
            gasYield = biogasYield,
            comment = statusComment
        )
    }
}

/**
 * Окремий Composable-компонент кнопки вибору режиму роботи біореактора.
 *
 * @param data Об'єкт з параметрами режиму.
 * @param isSelected Прапорець, що показує, чи обраний зараз цей режим.
 * @param modifier Модифікатор для налаштування ширини/ваги в Row.
 * @param onSelect Callback, який передає дані обраного режиму в батьківський компонент.
 */
@Composable
fun FermentationModeButton(
    data: FermentationModeData,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onSelect: (FermentationModeData) -> Unit
) {
    Button(
        onClick = { onSelect(data) },
        enabled = !isSelected, // Робимо активну кнопку візуально виділеною (неактивною для повторного кліку)
        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
        modifier = modifier
    ) {
        Text(
            text = data.modeName,
            fontSize = 12.sp,
            maxLines = 1
        )
    }
}

/**
 * Окремий Composable-компонент інформаційної картки для відображення
 * поточних показників біогазової установки.
 */
@Composable
fun BiogasInfoCard(
    mode: String,
    temperature: Int,
    gasYield: Int,
    comment: String
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE8F5E9) // Світло-зелений відтінок під тематику біоенергетики
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Режим ферментації: $mode",
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Температура в реакторі: $temperature °C",
                fontSize = 17.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Прогнозований вихід біогазу: $gasYield м³/год",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Статус: $comment",
                fontSize = 15.sp,
                color = Color.DarkGray
            )
        }
    }
}