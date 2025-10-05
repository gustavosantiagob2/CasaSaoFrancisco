package com.example.casasaofracisco.views.components.button

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.LooksOne
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ButtonDefault(
    modifier: Modifier = Modifier,
    text: String? = null,
    iconRes: ImageVector? = null,
    oncClick: () -> Unit
) {
    Button(
        modifier = modifier.heightIn(56.dp),
        shape = RoundedCornerShape(16.dp),
        contentPadding = if (text == null && iconRes != null) PaddingValues(0.dp) else ButtonDefaults.ContentPadding ,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Black
        ),
        onClick = oncClick
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            iconRes?.let { Icon(
                imageVector = iconRes,
                contentDescription = "Icone do botão"
            ) }
            text?.let { Text(text = text.uppercase(), style = MaterialTheme.typography.labelLarge) }
        }
    }
}

@Preview
@Composable
private fun ButtonDefaultPreview() {
    MaterialTheme {
        ButtonDefault(
            modifier = Modifier.fillMaxWidth(),
            text = "Confirmar",
            iconRes = Icons.Rounded.LooksOne,
        ) {}
    }
}

@Preview
@Composable
private fun ButtonDefaultNoIconPreview() {
    MaterialTheme {
        ButtonDefault(
            modifier = Modifier.fillMaxWidth(),
            text = "Confirmar",
            iconRes = null
        ) {}
    }
}

@Preview
@Composable
private fun ButtonDefaultNoTextPreview() {
    ButtonDefault(
        modifier = Modifier,
        iconRes = Icons.Rounded.ArrowBack,
    ) {}
}