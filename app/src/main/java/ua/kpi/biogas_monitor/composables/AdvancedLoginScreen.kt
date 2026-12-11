package ua.kpi.biogas_monitor.composables

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ua.kpi.biogas_monitor.forms.LoginForm
import ua.kpi.biogas_monitor.forms.RegistrationForm

/**
 * Головний екран Практичного заняття №4 (просунутий рівень).
 * Керує перемиканням між формами входу та реєстрації, виконує валідацію даних
 * та відображає індикатор завантаження під час обробки запиту.
 */
@Composable
fun AdvancedLoginScreen() {
    // Стан поточного режиму: false — вхід, true — реєстрація
    var isRegisterMode by remember { mutableStateOf(false) }

    // Стан індикатора завантаження
    var isLoading by remember { mutableStateOf(false) }

    // Область корутин для короткої імітації запиту авторизації/реєстрації
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // Адаптивність для невеликих екранів при відкритій клавіатурі
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (isRegisterMode) {
            // Відображення форми реєстрації
            RegistrationForm(
                onRegister = { name, email, password, confirmPassword ->
                    // Валідація введених даних
                    val validationResult = validateRegistration(name, email, password, confirmPassword)

                    // Запуск короткої індикації завантаження
                    coroutineScope.launch {
                        isLoading = true
                        delay(500)
                        isLoading = false
                    }

                    validationResult
                },
                onSwitchToLogin = { isRegisterMode = false }
            )
        } else {
            // Відображення форми авторизації
            LoginForm(
                onLogin = { login, password ->
                    val validationResult = validateLogin(login, password)

                    // Запуск короткої індикації завантаження
                    coroutineScope.launch {
                        isLoading = true
                        delay(500)
                        isLoading = false
                    }

                    validationResult
                },
                onSwitchToRegister = { isRegisterMode = true }
            )
        }

        // Індикатор процесу перевірки облікових даних
        if (isLoading) {
            Spacer(modifier = Modifier.height(16.dp))
            CircularProgressIndicator()
        }
    }
}

/**
 * Бізнес-логіка перевірки даних при авторизації.
 */
private fun validateLogin(login: String, password: String): String {
    return when {
        login.isBlank() || password.isBlank() -> "Будь ласка, заповніть усі поля"
        password.length < 4 -> "Пароль занадто короткий"
        else -> "Авторизація успішна! Доступ до системи надано."
    }
}

/**
 * Бізнес-логіка перевірки даних при реєстрації нового оператора.
 */
private fun validateRegistration(
    name: String,
    email: String,
    password: String,
    confirmPassword: String
): String {
    return when {
        name.isBlank() || email.isBlank() || password.isBlank() || confirmPassword.isBlank() ->
            "Заповніть усі поля форми"
        !email.contains("@") || !email.contains(".") ->
            "Введіть коректну адресу Email"
        password.length < 6 ->
            "Пароль має містити щонайменше 6 символів"
        password != confirmPassword ->
            "Паролі не співпадають"
        else ->
            "Реєстрація успішна! Обліковий запис оператора створено."
    }
}