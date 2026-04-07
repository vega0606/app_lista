package com.example.usolistas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.usolistas.ui.theme.UsoListasTheme

class RegistroActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UsoListasTheme {
                PantallaRegistro()
            }
        }
    }
}

data class TipoProducto(val nombre: String, val emoji: String)

val tiposProducto = listOf(
    TipoProducto("Tecnología", "💻"),
    TipoProducto("Ropa",       "👕"),
    TipoProducto("Alimentos",  "🍎"),
    TipoProducto("Hogar",      "🏠")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistro() {
    val context = LocalContext.current

    var nombre          by remember { mutableStateOf("") }
    var precio          by remember { mutableStateOf("") }
    var tipoSeleccionado by remember { mutableStateOf(tiposProducto[0]) }
    var expanded        by remember { mutableStateOf(false) }
    var mensajeExito    by remember { mutableStateOf(false) }
    var errorNombre     by remember { mutableStateOf(false) }
    var errorPrecio     by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registrar Producto") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Text("Ingresa los datos del producto", fontSize = 16.sp, fontWeight = FontWeight.Medium)

            // Nombre
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it; errorNombre = false },
                label = { Text("Nombre del producto") },
                modifier = Modifier.fillMaxWidth(),
                isError = errorNombre,
                supportingText = { if (errorNombre) Text("El nombre no puede estar vacío") },
                singleLine = true
            )

            // Precio
            OutlinedTextField(
                value = precio,
                onValueChange = { precio = it; errorPrecio = false },
                label = { Text("Precio (COP)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                isError = errorPrecio,
                supportingText = { if (errorPrecio) Text("Ingresa un precio válido") },
                singleLine = true
            )

            // Tipo de producto — Dropdown
            Text("Tipo de producto", fontWeight = FontWeight.Medium)
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = "${tipoSeleccionado.emoji} ${tipoSeleccionado.nombre}",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Selecciona el tipo") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    tiposProducto.forEach { tipo ->
                        DropdownMenuItem(
                            text = { Text("${tipo.emoji} ${tipo.nombre}") },
                            onClick = { tipoSeleccionado = tipo; expanded = false }
                        )
                    }
                }
            }

            // Mensaje de éxito
            if (mensajeExito) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "✅ Producto registrado correctamente",
                        modifier = Modifier.padding(12.dp),
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Botón registrar
            Button(
                onClick = {
                    errorNombre = nombre.isBlank()
                    errorPrecio = precio.toDoubleOrNull() == null

                    if (!errorNombre && !errorPrecio) {
                        ProductoData.lista.add(
                            Producto(
                                nombre = nombre.trim(),
                                precio = precio.toDouble(),
                                tipo   = tipoSeleccionado.nombre,
                                emoji  = tipoSeleccionado.emoji
                            )
                        )
                        nombre = ""
                        precio = ""
                        tipoSeleccionado = tiposProducto[0]
                        mensajeExito = true
                    }
                },
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text("Registrar Producto", fontSize = 16.sp)
            }

            OutlinedButton(
                onClick = { (context as? RegistroActivity)?.finish() },
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text("← Volver al inicio")
            }
        }
    }
}