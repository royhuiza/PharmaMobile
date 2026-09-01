package pe.edu.upeu.pharmamobile.presentation.producto

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import pe.edu.upeu.pharmamobile.domain.model.Producto

@Composable
fun ProductoScreen() {
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }

    var mensaje by remember { mutableStateOf("") }
    var intentoRegistrar by remember { mutableStateOf(false) }

    val precioValor = precio.toDoubleOrNull()
    val stockValor = stock.toIntOrNull()

    val nombreError = if (intentoRegistrar && nombre.isBlank()) {
        "El nombre es obligatorio."
    } else {
        null
    }

    val precioError = if (intentoRegistrar) {
        when {
            precioValor == null -> "Ingrese un precio numérico."
            precioValor <= 0 -> "El precio debe ser mayor que cero."
            else -> null
        }
    } else {
        null
    }

    val stockError = if (intentoRegistrar) {
        when {
            stockValor == null -> "Ingrese un stock entero."
            stockValor < 0 -> "El stock no puede ser negativo."
            else -> null
        }
    } else {
        null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("PharmaMobil")
        Text("Registro de Producto")

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            isError = nombreError != null,
            supportingText = {
                nombreError?.let { Text(it) }
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = precio,
            onValueChange = { precio = it },
            label = { Text("Precio") },
            isError = precioError != null,
            supportingText = {
                precioError?.let { Text(it) }
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = stock,
            onValueChange = { stock = it },
            label = { Text("Stock") },
            isError = stockError != null,
            supportingText = {
                stockError?.let { Text(it) }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                intentoRegistrar = true

                val precioNumero = precio.toDoubleOrNull()
                val stockNumero = stock.toIntOrNull()

                mensaje = when {
                    nombre.isBlank() -> "El nombre es obligatorio."
                    precioNumero == null -> "Ingrese un precio numérico."
                    precioNumero <= 0 -> "El precio debe ser mayor que cero."
                    stockNumero == null -> "Ingrese un stock entero."
                    stockNumero < 0 -> "El stock no puede ser negativo."
                    else -> {
                        val producto = Producto(
                            Id = 0L,
                            nombre = nombre.trim(),
                            precio = precioNumero,
                            stock = stockNumero
                        )

                        nombre = ""
                        precio = ""
                        stock = ""
                        intentoRegistrar = false

                        "Producto ${producto.nombre} registrado correctamente."
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar")
        }

        if (mensaje.isNotBlank()) {
            Text(mensaje)
        }
    }
}
