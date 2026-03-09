package com.example.kotlinagenda

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource

import kotlinagenda.composeapp.generated.resources.Res
import kotlinagenda.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    var nombre by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    val contactos = remember { mutableStateListOf<Contacto>() }
    var mensaje by remember { mutableStateOf("") }
    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                "Agenda de Contactos", fontSize = 26.sp, style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = telefono,
                onValueChange = { telefono = it },
                label = { Text("Telefono") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    if (nombre.isNotEmpty() && telefono.isNotEmpty()) {
                        contactos.add(Contacto(nombre, telefono))
                        mensaje = "Contacto $nombre y $telefono añadidos"
                        nombre = ""
                        telefono = ""
                    } else {
                        mensaje = "Completa todos los campos"
                    }

                }
            ) {
                Text("Añadir Contactos")
            }

            if (mensaje.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(mensaje, color = MaterialTheme.colorScheme.primary)
            }

            Spacer(Modifier.height(20.dp))
            Divider()
            LazyColumn (
                modifier = Modifier.fillMaxSize()
            ) {
                items(contactos) { contacto ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        elevation = 4.dp,
                    ) {
                        Row (
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(contacto.nombre, style = MaterialTheme.typography.bodySmall)
                            Text(contacto.telefono, style = MaterialTheme.typography.bodySmall)
                            Button(
                                onClick = {
                                    contactos.remove(contacto)
                                }
                            ) {
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}