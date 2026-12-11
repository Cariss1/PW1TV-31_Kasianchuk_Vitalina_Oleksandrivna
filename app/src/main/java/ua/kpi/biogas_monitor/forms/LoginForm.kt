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
 * Composable-компонент форми авторизації оператора біогазової установки.
 *
 * @param onLogin Callback для перевірки логіна та пароля; повертає текст результату.
 * @param onSwitchToRegister Callback для переходу на форму реєстрації.
 */
@Composable
fun LoginForm(
    onLogin: (String, String) -> String,
    onSwitchToRegister: () -> Unit
) {
    // Стани для зберігання введеного логіна, пароля та повідомлення про статус входу
    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    // Заголовок форми входу
    Text(
        text = "Авторизація оператора\nБіогазової установки",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 16.dp)
    )

    // Поле введення логіна або табельного номера оператора
    OutlinedTextField(
        value = login,
        onValueChange = { login = it },
        label = { Text("Логін оператора") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Поле введення пароля з маскуванням символів
    OutlinedTextField(
        value = password,
        onValueChange = { password = it },
        label = { Text("Пароль") },
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(16.dp))

    // Кнопка підтвердження входу
    Button(
        onClick = { message = onLogin(login, password) },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Увійти")
    }

    Spacer(modifier = Modifier.height(8.dp))

    // Кнопка переходу до реєстрації нового оператора
    TextButton(onClick = onSwitchToRegister) {
        Text("Ще немає акаунту? Зареєструватися")
    }

    Spacer(modifier = Modifier.height(12.dp))

    // Відображення повідомлення про помилку або успішний вхід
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