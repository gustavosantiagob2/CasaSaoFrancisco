package com.example.casasaofracisco.view.components.calculatorComp


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.casasaofracisco.viewModel.ui.theme.brownLogoDark
import com.example.casasaofracisco.viewModel.ui.theme.brownLogoLight

@Composable
fun BoxCard(
    modifier: Modifier,
    icon: ImageVector,
    color: Color,
    text: String,
) {
    Column(
        modifier = modifier
            .width(205.dp)
            .clip(RoundedCornerShape(15.dp))
            .background(color)
            .width(30.dp)
            .height(80.dp)
            .padding(vertical = 18.dp, horizontal = 18.dp),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            modifier = Modifier
                .fillMaxHeight(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = icon.toString()
            )
            Spacer(modifier = Modifier.width(25.dp))
            Text(
                text = text,
                color = brownLogoDark,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
            )
        }

    }
}

@Preview(showSystemUi = true)
@Composable
private fun BoxCardPreview() {
    BoxCard(
        Modifier,
        icon = Icons.Rounded.Payments,
        color = brownLogoLight,
        text = "Pagamento",
    )
}