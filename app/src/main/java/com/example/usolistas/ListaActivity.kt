package com.example.usolistas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.usolistas.ui.theme.UsoListasTheme
import java.text.NumberFormat
import java.util.Locale

class ListaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UsoListasTheme {
                PantallaLista()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLista() {
    val context = LocalContext.current
    val productos = remember { mutableStateListOf<Producto>().also { it.addAll(ProductoData.lista) } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Productos registrados (${productos.size})") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        if (productos.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("📦", fontSize = 64.sp)
                    Spacer(Modifier.height(16.dp))
                    Text("No hay productos registrados", fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(24.dp))
                    OutlinedButton(onClick = { (context as? ListaActivity)?.finish() }) {
                        Text("← Volver al inicio")
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(productos) { producto ->
                    ProductoCard(producto)
                }
                item {
                    Spacer(Modifier.height(4.dp))
                    OutlinedButton(
                        onClick = { (context as? ListaActivity)?.finish() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("← Volver al inicio")
                    }
                }
            }
        }
    }
}

@Composable
fun ProductoCard(producto: Producto) {
    val formatoPrecio = NumberFormat.getCurrencyInstance(Locale("es", "CO"))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Emoji como "imagen" del tipo
            Text(
                text = producto.emoji,
                fontSize = 48.sp,
                modifier = Modifier.size(64.dp).wrapContentSize(Alignment.Center)
            )

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(producto.nombre, fontWeight = FontWeight.Bold, fontSize = 16.sp, maxLines = 1)
                Spacer(Modifier.height(4.dp))
                Text(
                    text = formatoPrecio.format(producto.precio),
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(6.dp))
                SuggestionChip(
                    onClick = {},
                    label = { Text(producto.tipo, fontSize = 12.sp) }
                )
            }
        }
    }
}