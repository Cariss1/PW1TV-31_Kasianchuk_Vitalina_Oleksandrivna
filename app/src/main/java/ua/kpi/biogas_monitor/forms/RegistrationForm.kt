package ua.kpi.biogas_monitor.forms

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Composable-компонент форми реєстрації нового оператора біогазової установки.
 *
 * @param onRegister Callback для валідації даних реєстрації (ім'я, email, пароль, підтвердження).
 * @param onSwitchToLogin Callback для повернення на форму авторизації.
 */
@Composable
fun RegistrationForm(
    onRegister: (String, String, String, String) -> String,
    onSwitchToLogin: () -> Unit
) {
    // Стани полів форми реєстрації
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    // Заголовок форми реєстрації
    Text(
        text = "Реєстрація оператора\nБіогазової установки",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 16.dp)
    )

    // Поле введення імені оператора
    OutlinedTextField(
        value = name,
        onValueChange = { name = it },
        label = { Text("Ім'я та прізвище") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Поле введення робочої електронної пошти
    OutlinedTextField(
        value = email,
        onValueChange = { email = it },
        label = { Text("Робочий Email") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Поле введення пароля
    OutlinedTextField(
        value = password,
        onValueChange = { password = it },
        label = { Text("Пароль (мін. 6 символів)") },
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Поле підтвердження пароля
    OutlinedTextField(
        value = confirmPassword,
        onValueChange = { confirmPassword = it },
        label = { Text("Підтвердження пароля") },
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(16.dp))

    // Кнопка реєстрації
    Button(
        onClick = { message = onRegister(name, email, password, confirmPassword) },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Зареєструватися")
    }

    Spacer(modifier = Modifier.height(8.dp))

    // Кнопка переходу до авторизації
    TextButton(onClick = onSwitchToLogin) {
        Text("Вже є акаунт? Увійти")
    }

    Spacer(modifier = Modifier.height(12.dp))

    // Відображення результату валідації
    if (message.isNotEmpty()) {
        Text(
            text = message,
            color = if (message.contains("успішна")) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.error
            }
        )
    }
}