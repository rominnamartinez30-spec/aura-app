package com.gsh.aura.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.gsh.aura.R
import com.gsh.aura.domain.model.Cita
import com.gsh.aura.ui.viewmodel.CitaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    nombreUsuario: String,
    usuarioId: Int,
    viewModel: CitaViewModel = hiltViewModel()
) {

    val citas by viewModel.citas.collectAsState()


    LaunchedEffect(usuarioId) {
        viewModel.cargarCitas(usuarioId)
    }

    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showDialog = true },
                containerColor = Color(0xFF1565C0)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar cita", tint = Color.White)
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.White)
                .padding(16.dp)
        ) {
            Text(
                text = stringResource(id = R.string.saludo, nombreUsuario),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0D47A1)
            )
            Text(
                text = stringResource(id = R.string.mensaje_citas_semana, citas.size),
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(id = R.string.proximas_citas),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0D47A1)
                )
            }

            if (citas.isEmpty()) {
                Text("No tienes citas programadas", modifier = Modifier.padding(16.dp), color = Color.Gray)
            } else {
                LazyColumn {
                    items(citas) { cita ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F9FF))
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .background(Color(0xFFE3F2FD), shape = RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.Favorite, contentDescription = null, tint = Color(0xFF1565C0))
                                }

                                Spacer(modifier = Modifier.width(16.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = cita.doctor, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                                    Text(text = cita.especialidad, fontSize = 14.sp, color = Color.Gray)
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(text = "${cita.fecha} • ${cita.hora}", fontSize = 12.sp, color = Color.DarkGray)
                                }

                                IconButton(onClick = { viewModel.eliminarCita(cita.id) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color.Gray)
                                }
                            }
                        }
                    }
                }
            }
        }
    }


    if (showDialog) {
        var doctor by remember { mutableStateOf("") }
        var especialidad by remember { mutableStateOf("") }
        var fecha by remember { mutableStateOf("") }
        var hora by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(stringResource(id = R.string.titulo_agregar_cita)) },
            text = {
                Column {
                    OutlinedTextField(value = doctor, onValueChange = { doctor = it }, label = { Text("Doctor") })
                    OutlinedTextField(value = especialidad, onValueChange = { especialidad = it }, label = { Text("Especialidad") })
                    OutlinedTextField(value = fecha, onValueChange = { fecha = it }, label = { Text("Fecha (Ej. 15 Oct)") })
                    OutlinedTextField(value = hora, onValueChange = { hora = it }, label = { Text("Hora (Ej. 4:00 PM)") })
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (doctor.isNotBlank() && especialidad.isNotBlank()) {
                        viewModel.agregarCita(doctor, especialidad, fecha, hora, usuarioId)
                        showDialog = false
                    }
                }) {
                    Text(stringResource(id = R.string.btn_guardar))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text(stringResource(id = R.string.btn_cancelar))
                }
            }
        )
    }
}