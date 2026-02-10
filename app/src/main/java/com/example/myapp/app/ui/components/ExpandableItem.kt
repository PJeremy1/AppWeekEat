package com.example.myapp.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapp.app.ui.model.MainItem

@Composable
fun ExpandableItem(
    item: MainItem,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = { expanded = !expanded }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = item.nombre)

            if (expanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = item.descripcion)

                Spacer(modifier = Modifier.height(8.dp))
                Row {
                    Button(onClick = onEdit) {
                        Text("Modificar")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = onDelete) {
                        Text("Eliminar")
                    }
                }
            }
        }
    }
}