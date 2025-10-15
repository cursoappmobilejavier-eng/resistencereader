package com.example.resistencereader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.resistencereader.models.ColorCode
import com.example.resistencereader.models.calcularResistencia
import com.example.resistencereader.ui.theme.ResistencereaderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ResistencereaderTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ResistenciaApp()
                }
            }
        }
    }
}

@Composable
fun ResistenciaApp() {
    var banda1 by remember { mutableStateOf(ColorCode.BROWN) }
    var banda2 by remember { mutableStateOf(ColorCode.BLACK) }
    var multiplicador by remember { mutableStateOf(ColorCode.RED) }

    val resultado by remember(banda1, banda2, multiplicador) {
        derivedStateOf {
            calcularResistencia(banda1, banda2, multiplicador)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Calculadora de Resistencia",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        val coloresDeDigitos = ColorCode.values().filter { it.value <= 9 }

        BandSelector(
            label = "Banda 1",
            selectedColor = banda1,
            colors = coloresDeDigitos,
            onColorSelected = { banda1 = it }
        )
        Spacer(modifier = Modifier.height(16.dp))

        BandSelector(
            label = "Banda 2",
            selectedColor = banda2,
            colors = coloresDeDigitos,
            onColorSelected = { banda2 = it }
        )
        Spacer(modifier = Modifier.height(16.dp))

        BandSelector(
            label = "Multiplicador",
            selectedColor = multiplicador,
            colors = coloresDeDigitos,
            onColorSelected = { multiplicador = it }
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "Resultado:",
            style = MaterialTheme.typography.labelLarge
        )
        Text(
            text = resultado,
            style = MaterialTheme.typography.displaySmall,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BandSelector(
    label: String,
    selectedColor: ColorCode,
    colors: List<ColorCode>,
    onColorSelected: (ColorCode) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column(horizontalAlignment = Alignment.Start) {
        Text(label, style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(4.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            TextField(
                value = selectedColor.colorName,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                colors.forEach { color ->
                    DropdownMenuItem(
                        text = { Text(color.colorName) },
                        onClick = {
                            onColorSelected(color)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

