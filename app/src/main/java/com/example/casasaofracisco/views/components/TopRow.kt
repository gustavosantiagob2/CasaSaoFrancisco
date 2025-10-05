package com.example.casasaofracisco.views.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@Composable
fun TopRow(
    modifier: Modifier,
    navHostController: NavHostController,
    title: String,
    iconStart: ImageVector?,
    iconEnd: ImageVector?,
    onClickIconEnd: () -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        iconStart?.let {
            Icon(
                modifier = Modifier
                    .clickable {
                        navHostController.popBackStack()
                    },
                imageVector = iconStart ,
                contentDescription = iconStart.toString(),
                tint = Color.Black
            )
        }
        Spacer(Modifier.weight(1F))
        Text(
            modifier = Modifier
                .align(Alignment.CenterVertically),
            text = title,
            color = Color.Black,
            fontSize = 15.sp,
            maxLines = 1
        )
        Spacer(Modifier.weight(1F))
        iconEnd?.let {
            Icon(
                modifier = Modifier
                    .clickable {onClickIconEnd()},
                imageVector = iconEnd,
                contentDescription = Icons.Rounded.Payments.toString(),
                tint = Color.Black
            )
        }
    }
}

@Preview
@Composable
private fun RowTopWithIconPreview() {
    val navController = rememberNavController()
    TopRow(
        Modifier,
        navController,
        "Vender Agora",
        Icons.Rounded.ArrowBackIosNew,
        Icons.Rounded.ShoppingCart,
    ){}
}

@Preview
@Composable
private fun RowTopWithoutIconPreview() {
    val navController = rememberNavController()
    TopRow(
        Modifier,
        navController,
        "Vender Agora",
        Icons.Rounded.ArrowBackIosNew,
        null
    ){}
}