package com.tecsup.laboratorio_09.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.tecsup.laboratorio_09.viewmodel.InstructorViewModel
import com.tecsup.laboratorio_09.data.model.Instructor

@Composable
fun InstructorListScreen(viewModel: InstructorViewModel) {
    val instructorsState = viewModel.instructors.collectAsState()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Lista de Instructores",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn {
                items(instructorsState.value) { instructor ->
                    InstructorRow(
                        instructor = instructor,
                        onDelete = { viewModel.deleteInstructor(it) }
                    )
                    Divider(modifier = Modifier.padding(vertical = 4.dp))
                }
            }
        }
    }
}

@Composable
fun InstructorRow(instructor: Instructor, onDelete: (Instructor) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "${instructor.apellido}, ${instructor.nombre}",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Horas dictadas: ${instructor.horasDictadas}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Pago por hora: $/. ${instructor.pagoPorHora}",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        IconButton(onClick = { onDelete(instructor) }) {
            Text(
                text = "🗑️",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.Red
            )
        }
    }
}