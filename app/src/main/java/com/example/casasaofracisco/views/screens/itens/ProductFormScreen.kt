package com.example.casasaofracisco.views.screens.itens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.casasaofracisco.R
import com.example.casasaofracisco.models.classes.Product
import java.math.BigDecimal
import java.text.DecimalFormat

@Composable
fun ProductFormScreen(modifier: Modifier = Modifier) {
    var url by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        if (url.isNotBlank()) {
            AsyncImage(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                model = url,
                contentDescription = "Product name",
                contentScale = ContentScale.Crop,
                placeholder = painterResource(id = R.drawable.logo),
                error = painterResource(id = R.drawable.ic_launcher_background)
            )
        }
        Text(
            modifier = Modifier
                .fillMaxWidth(),
            fontSize = 28.sp,
            text = "Criando Produtos"
        )
        TextField(
            modifier = Modifier
                .fillMaxWidth(),
            label = {
                Text(
                    text = "Url da imagem"
                )
            },
            value = url,
            onValueChange = { url = it },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri, imeAction = ImeAction.Next)
        )
        TextField(
            modifier = Modifier
                .fillMaxWidth(),
            label = {
                Text(
                    text = "Nome"
                )
            },
            value = name,
            onValueChange = { name = it },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next, capitalization = KeyboardCapitalization.Words)
        )
        val formatter = remember { DecimalFormat("#.##") }
        TextField(
            modifier = Modifier
                .fillMaxWidth(),
            label = {
                Text(
                    text = "Preço"
                )
            },
            value = price,
            onValueChange = {
                try {
                    price = formatter.format(BigDecimal(it))
                }catch (e : IllegalArgumentException){
                    if (it.isBlank()){
                        price = it
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal, imeAction = ImeAction.Next, capitalization = KeyboardCapitalization.Sentences)
        )
        TextField(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp),
            label = {
                Text(
                    text = "Descrição"
                )
            },
            value = description,
            onValueChange = { description = it },
        )
        Button(
            modifier = Modifier
                .fillMaxWidth(),
            onClick = {
                val convertedPrice = try {
                    BigDecimal(price)
                } catch (e: Exception) {
                    BigDecimal.ZERO
                }

                Product(
                    id = 1,
                    typeProduct = 1,
                    name = name,
                    description = description,
                    price = convertedPrice,
                    image = url
                )
            }
        ) {
            Text(
                text = "Salvar"
            )
        }
    }
}

@Preview(apiLevel = 34, showSystemUi = true)
@Composable
private fun ProductFormScreenPreview() {
    ProductFormScreen()
}