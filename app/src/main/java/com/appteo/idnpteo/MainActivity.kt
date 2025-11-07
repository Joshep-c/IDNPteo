package com.appteo.idnpteo

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.appteo.idnpteo.ui.theme.IDNPteoTheme
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

private val Context.dataStore by preferencesDataStore(name = "med_prefs")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IDNPteoTheme {
                MedicineReminderScreen(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding()
                )
            }
        }
    }
}

@Composable
fun MedicineReminderScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val medicamentoKey = stringPreferencesKey("medicamento")
    val dosisKey = stringPreferencesKey("dosis")
    val horaKey = stringPreferencesKey("hora")
    val fontSizeKey = floatPreferencesKey("fontSize")

    var medicamento by remember { mutableStateOf("") }
    var dosis by remember { mutableStateOf("") }
    var horaRecordatorio by remember { mutableStateOf("") }
    var fontSize by remember { mutableStateOf(16f) }

    val scrollState = rememberScrollState()

    LaunchedEffect(Unit) {
        val prefs = context.dataStore.data.first()
        medicamento = prefs[medicamentoKey] ?: ""
        dosis = prefs[dosisKey] ?: ""
        horaRecordatorio = prefs[horaKey] ?: ""
        fontSize = prefs[fontSizeKey] ?: 16f
    }

    fun guardarPreferencias() {
        scope.launch {
            context.dataStore.edit { prefs ->
                prefs[medicamentoKey] = medicamento
                prefs[dosisKey] = dosis
                prefs[horaKey] = horaRecordatorio
                prefs[fontSizeKey] = fontSize
            }
        }
    }

    Column(
        modifier = modifier
            .padding(24.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Recordatorio de Medicamento",
            fontSize = (fontSize + 12).sp,
            modifier = Modifier.padding(bottom = 24.dp),
            textAlign = TextAlign.Center
        )

        OutlinedTextField(
            value = medicamento,
            onValueChange = {
                medicamento = it
                guardarPreferencias()
            },
            label = { Text("Medicamento", fontSize = fontSize.sp) },
            textStyle = androidx.compose.ui.text.TextStyle(fontSize = fontSize.sp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            singleLine = true
        )

        OutlinedTextField(
            value = dosis,
            onValueChange = {
                dosis = it
                guardarPreferencias()
            },
            label = { Text("Dosis o cantidad", fontSize = fontSize.sp) },
            textStyle = androidx.compose.ui.text.TextStyle(fontSize = fontSize.sp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            singleLine = true
        )

        OutlinedTextField(
            value = horaRecordatorio,
            onValueChange = {
                horaRecordatorio = it
                guardarPreferencias()
            },
            label = { Text("Hora del recordatorio (HH:MM)", fontSize = fontSize.sp) },
            textStyle = androidx.compose.ui.text.TextStyle(fontSize = fontSize.sp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 16.dp),
            thickness = 2.dp,
            color = Color(0xFFE0E0E0)
        )

        Text(
            text = "Tamaño de fuente: ${fontSize.toInt()}",
            fontSize = (fontSize).sp,
            color = Color(0xFF333333),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            textAlign = TextAlign.Center
        )

        Slider(
            value = fontSize,
            onValueChange = {
                fontSize = it
                guardarPreferencias()
            },
            valueRange = 14f..32f,
            steps = 17,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 12.dp)
        )

        Button(
            onClick = {
                when {
                    medicamento.isBlank() ->
                        Toast.makeText(context, "Ingrese el medicamento", Toast.LENGTH_SHORT).show()
                    dosis.isBlank() ->
                        Toast.makeText(context, "Ingrese la dosis", Toast.LENGTH_SHORT).show()
                    horaRecordatorio.isBlank() ->
                        Toast.makeText(context, "Ingrese la hora", Toast.LENGTH_SHORT).show()
                    else -> {
                        val mensaje = "Guardado: $medicamento, $dosis, $horaRecordatorio"
                        Toast.makeText(context, mensaje, Toast.LENGTH_LONG).show()
                        guardarPreferencias()
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "GUARDAR RECORDATORIO",
                fontSize = fontSize.sp
            )
        }
    }
}
