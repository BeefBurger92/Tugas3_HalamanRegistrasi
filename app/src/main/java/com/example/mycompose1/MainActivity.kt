package com.example.mycompose1

import android.app.DatePickerDialog
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val darkGoldTheme = darkColorScheme(
                primary = Color(0xFFFFD700),
                onPrimary = Color.Black,
                background = Color.Black,
                onBackground = Color(0xFFFFD700),
                surface = Color(0xFF1C1C1C),
                onSurface = Color.White
            )

            MaterialTheme(
                colorScheme = darkGoldTheme
            ) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    RegistrationScreen()
                }
            }
        }
    }
}

@Composable
fun RegistrationScreen() {
    var nim by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var tglLahir by remember { mutableStateOf("") }
    var submittedMessage by remember { mutableStateOf<String?>(null) }

    val ctx = LocalContext.current
    val calendar = remember { Calendar.getInstance() }
    val datePicker = remember {
        DatePickerDialog(
            ctx,
            { _, year, month, dayOfMonth ->
                tglLahir = String.format("%02d-%02d-%04d", dayOfMonth, month + 1, year)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
    }

    val emailValid = remember(email) { android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() }
    val formValid = nim.isNotBlank() && nama.isNotBlank() && emailValid && tglLahir.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header dengan nama dan NIM kamu
        Text(
            text = "Fauzan Hafiz Wiryamanta",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "235150401111021",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = "Form Registrasi",
            style = MaterialTheme.typography.headlineSmall.copy(
                color = MaterialTheme.colorScheme.primary
            )
        )

        OutlinedTextField(
            value = nim,
            onValueChange = { nim = it.filter { c -> c.isDigit() } },
            label = { Text("NIM") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            isError = email.isNotBlank() && !emailValid,
            supportingText = {
                if (email.isNotBlank() && !emailValid) Text("Format email tidak valid")
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = tglLahir,
            onValueChange = {},
            readOnly = true,
            label = { Text("Tanggal Lahir") },
            placeholder = { Text("DD-MM-YYYY") },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { datePicker.show() }
        )

        Button(
            onClick = {
                submittedMessage = "Terdaftar:\nNIM: $nim\nNama: $nama\nEmail: $email\nTgl Lahir: $tglLahir"
            },
            enabled = formValid,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("DAFTAR")
        }

        submittedMessage?.let { msg ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF2C2C2C))
            ) {
                Text(
                    text = msg,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.primary
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RegistrationPreview() {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFFFFD700),
            background = Color.Black,
            onBackground = Color(0xFFFFD700),
            surface = Color(0xFF1C1C1C),
            onSurface = Color.White
        )
    ) {
        RegistrationScreen()
    }
}
