package ua.kpi.biogas_monitor.composables

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import ua.kpi.biogas_monitor.data.BiogasCalculationResult
import ua.kpi.biogas_monitor.data.BiogasCalculator

@Composable
fun AdvancedBiogasScreen() {
    // Стани для трьох вхідних параметрів користувача
    var biogasFlow by remember { mutableStateOf("") }
    var methanePercent by remember { mutableStateOf("") }
    var efficiencyPercent by remember { mutableStateOf("") }

    // Стан для збереження результату обчислень
    var calculationResult by remember { mutableStateOf(BiogasCalculationResult()) }

    // Екземпляр класу бізнес-логіки
    val calculator = remember { BiogasCalculator() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Розрахунок потужності біогазової установки",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = biogasFlow,
            onValueChange = { biogasFlow = it },
            label = { Text("Витрата біогазу (м³/год)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = methanePercent,
            onValueChange = { methanePercent = it },
            label = { Text("Вміст метану CH₄ (%)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = efficiencyPercent,
            onValueChange = { efficiencyPercent = it },
            label = { Text("Електричний ККД когенератора (%)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                calculationResult = calculator.calculatePowerAdvanced(
                    biogasFlowInput = biogasFlow,
                    methanePercentInput = methanePercent,
                    efficiencyPercentInput = efficiencyPercent
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Розрахувати потужність")
        }

        // Виведення результатів розрахунку
        Text(
            text = "Електрична потужність: ${calculationResult.electricPowerKw} кВт",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Теплова потужність: ${calculationResult.thermalPowerKw} кВт",
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = "Витрата чистого CH₄: ${calculationResult.pureMethaneFlow} м³/год",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}