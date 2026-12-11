package ua.kpi.biogas_monitor.data

import kotlin.math.roundToInt

/**
 * Модель результату комплексного розрахунку біогазової установки.
 *
 * @property electricPowerKw Згенерована електрична потужність (кВт).
 * @property thermalPowerKw Корисна теплова потужність когенератора (кВт).
 * @property pureMethaneFlow Об'єм чистого метану в потоці (м³/год).
 */
data class BiogasCalculationResult(
    val electricPowerKw: Double = 0.0,
    val thermalPowerKw: Double = 0.0,
    val pureMethaneFlow: Double = 0.0
)

/**
 * Клас бізнес-логіки для розрахунку енергетичних параметрів біогазової установки.
 * Відокремлений від UI-компонентів для забезпечення модульності та масштабування проєкту.
 */
class BiogasCalculator {

    companion object {
        // Теплотворна здатність чистого метану (кВт·год/м³)
        private const val METHANE_CALORIFIC_VALUE = 10.0

        // Типова частка метану (60%) та електричний ККД (38%) для спрощених розрахунків
        private const val DEFAULT_METHANE_SHARE = 0.60
        private const val DEFAULT_ELECTRIC_EFFICIENCY = 0.38

        // Типовий тепловий ККД когенераційної установки (45%)
        private const val DEFAULT_THERMAL_EFFICIENCY = 0.45
    }

    /**
     * Базовий рівень: розрахунок електричної потужності за одним параметром (витратою біогазу).
     *
     * @param biogasFlowInput Витрата біогазу (м³/год) у вигляді рядка з поля вводу.
     * @return Електрична потужність у кВт, округлена до 2 знаків після коми.
     */
    fun calculatePowerBasic(biogasFlowInput: String): Double {
        val flow = biogasFlowInput.replace(',', '.').toDoubleOrNull() ?: 0.0
        if (flow <= 0.0) return 0.0

        val rawPower = flow * METHANE_CALORIFIC_VALUE * DEFAULT_METHANE_SHARE * DEFAULT_ELECTRIC_EFFICIENCY
        return roundToTwoDecimals(rawPower)
    }

    /**
     * Середній рівень: розрахунок електричної потужності за витратою біогазу та вмістом метану.
     *
     * @param biogasFlowInput Витрата біогазу (м³/год).
     * @param methanePercentInput Концентрація метану CH4 у біогазі (%).
     * @return Електрична потужність у кВт, округлена до 2 знаків після коми.
     */
    fun calculatePowerMedium(
        biogasFlowInput: String,
        methanePercentInput: String
    ): Double {
        val flow = biogasFlowInput.replace(',', '.').toDoubleOrNull() ?: 0.0
        val methaneShare = (methanePercentInput.replace(',', '.').toDoubleOrNull() ?: 0.0) / 100.0

        if (flow <= 0.0 || methaneShare <= 0.0) return 0.0

        val rawPower = flow * METHANE_CALORIFIC_VALUE * methaneShare * DEFAULT_ELECTRIC_EFFICIENCY
        return roundToTwoDecimals(rawPower)
    }

    /**
     * Просунутий рівень: комплексний розрахунок електричної та теплової потужності
     * за трьома параметрами.
     *
     * @param biogasFlowInput Витрата біогазу (м³/год).
     * @param methanePercentInput Концентрація метану CH4 (%).
     * @param efficiencyPercentInput Електричний ККД когенераційної установки (%).
     * @return Об'єкт [BiogasCalculationResult] з електричною, тепловою потужністю та витратою CH4.
     */
    fun calculatePowerAdvanced(
        biogasFlowInput: String,
        methanePercentInput: String,
        efficiencyPercentInput: String
    ): BiogasCalculationResult {
        val flow = biogasFlowInput.replace(',', '.').toDoubleOrNull() ?: 0.0
        val methaneShare = (methanePercentInput.replace(',', '.').toDoubleOrNull() ?: 0.0) / 100.0
        val electricEfficiency = (efficiencyPercentInput.replace(',', '.').toDoubleOrNull() ?: 0.0) / 100.0

        if (flow <= 0.0 || methaneShare <= 0.0 || electricEfficiency <= 0.0) {
            return BiogasCalculationResult()
        }

        val pureMethane = flow * methaneShare
        val totalThermalEnergy = pureMethane * METHANE_CALORIFIC_VALUE

        val electricPower = totalThermalEnergy * electricEfficiency
        val thermalPower = totalThermalEnergy * DEFAULT_THERMAL_EFFICIENCY

        return BiogasCalculationResult(
            electricPowerKw = roundToTwoDecimals(electricPower),
            thermalPowerKw = roundToTwoDecimals(thermalPower),
            pureMethaneFlow = roundToTwoDecimals(pureMethane)
        )
    }

    /**
     * Допоміжний метод для коректного округлення значень з плаваючою точкою до 2 знаків.
     */
    private fun roundToTwoDecimals(value: Double): Double {
        return (value * 100.0).roundToInt() / 100.0
    }
}