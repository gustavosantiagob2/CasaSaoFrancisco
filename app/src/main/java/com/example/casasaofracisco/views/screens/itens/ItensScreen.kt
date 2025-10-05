package com.example.casasaofracisco.views.screens.itens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.casasaofracisco.models.classes.Product
import com.example.casasaofracisco.sampledata.sampleProducts
import com.example.casasaofracisco.sampledata.sampleSections
import com.example.casasaofracisco.views.components.itensComp.CardProductItem
import com.example.casasaofracisco.views.components.itensComp.SearchTextField

@Composable
fun ItemsScreen(
    navHostController: NavHostController,
    sections: Map<String, List<Product>>,
    searchText: String = "",
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {navHostController.navigate("AddItemScreen")}) {
                Icon(Icons.Default.Add, contentDescription = "Add icon")
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            Column {
                var text by remember { mutableStateOf(searchText) }
                val searchedProducts = remember(text) {
                    sampleProducts.filter { product ->
                        product.name.contains(text, true)
                                ||
                                product.description.contains(text, true)
                    }
                }
                SearchTextField(Modifier, text, onSearchChange = { text = it })
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {

                    if (text.isBlank()) {
                        for (section in sections) {
                            val title = section.key
                            val product = section.value
                            item {
                                ProductSection(title, product)
                            }
                        }
                    } else {
                        items(searchedProducts) { p ->
                            CardProductItem(p, Modifier.padding(horizontal = 16.dp))
                        }
                    }
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun ItemsScreenPreview() {
    val navController = rememberNavController()
    ItemsScreen(navController, sampleSections)

}

