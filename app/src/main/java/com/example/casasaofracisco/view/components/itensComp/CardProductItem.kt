package com.example.casasaofracisco.view.components.itensComp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.casasaofracisco.R
import com.example.casasaofracisco.model.classes.Product
import com.example.casasaofracisco.model.mocks.sampleProducts
import com.example.casasaofracisco.utils.toBrazilianCurrency
import com.example.casasaofracisco.viewModel.ui.theme.CasaSaoFraciscoTheme
import com.example.casasaofracisco.viewModel.ui.theme.brownLogoLight

@Composable
fun CardProductItem(
    product: Product,
    modifier: Modifier = Modifier,
    elevation: Dp = 4.dp,
) {
    ElevatedCard(
        modifier
            .fillMaxWidth()
            .heightIn(150.dp),

        ) {
        Column {
            AsyncImage(
                model = product.image,
                contentDescription = null,
                Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                placeholder = painterResource(id = R.drawable.logo_sem_fundo),
                contentScale = ContentScale.Crop
            )
            Column(
                Modifier
                    .fillMaxWidth()
                    .background(brownLogoLight)
                    .padding(16.dp)
            ) {
                Text(
                    text = product.name
                )
                Text(
                    text = product.price.toBrazilianCurrency()
                )
            }
            product.description?.let {
                Text(
                    text = product.description,
                    Modifier
                        .padding(16.dp)
                )
            }
        }
    }
}

@Preview
@Composable
private fun CardProductItemPreview() {
    CasaSaoFraciscoTheme {
        Surface {
            CardProductItem(
                product = sampleProducts.random(),
            )
        }
    }
}