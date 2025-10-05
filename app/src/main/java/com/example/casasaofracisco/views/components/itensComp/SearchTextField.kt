package com.example.casasaofracisco.views.components.itensComp

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SearchTextField(modifier: Modifier = Modifier, searchText: String, onSearchChange: (String) -> Unit) {
    OutlinedTextField(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        value = searchText,
        onValueChange = {
            onSearchChange(it)
        },
        shape = RoundedCornerShape(100),
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "icon Search ") },
        label = { Text(text = "Produto") },
        placeholder = { Text("Oque você procura??") }
    )
}