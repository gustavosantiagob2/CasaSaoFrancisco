package com.example.casasaofracisco.view.screens.calculate

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.casasaofracisco.R
import com.example.casasaofracisco.model.navigation.RoutScreen
import com.example.casasaofracisco.view.components.calculatorComp.BoxCard
import com.example.casasaofracisco.viewModel.ui.theme.brownLogoLight

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun ChooseScreen(navController: NavHostController) {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp)
    ) {
        val (image, row) = createRefs()
        Row(
            modifier = Modifier
                .constrainAs(image) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
        ) {
            Image(
                modifier = Modifier
                    .height(500.dp),
                painter = painterResource(R.drawable.logo_sem_fundo),
                contentDescription = "Logo Casa de Ração São Francisco",
                contentScale = ContentScale.FillHeight
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .constrainAs(row) {
                    top.linkTo(image.bottom, margin = 150.dp)
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            BoxCard(
                Modifier
                    .clickable { navController.navigate(RoutScreen.paymentScreen.rout) },
                icon = Icons.Rounded.Payments,
                color = brownLogoLight,
                text = "Pagamento",
            )
            Spacer(modifier = Modifier.width(8.dp))
            BoxCard(
                Modifier
                    .clickable { navController.navigate(RoutScreen.itemsScreen.rout) },
                icon = Icons.Rounded.ShoppingCart,
                color = brownLogoLight,
                text = "Items",
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun ScreenChoosePreview() {
    val navController = rememberNavController()
    ChooseScreen(navController)
}

@Preview(
    showSystemUi = true,
    widthDp = 163,
    heightDp = 327,
//    device = "spec:width=163dp,height=327dp,dpi=420,isRound=false,chinSize=0dp",
    name = "MOTO G04S"
)
@Composable
private fun ScreenChoosePreviewMotoG() {
    val navController = rememberNavController()
    ChooseScreen(navController)
}