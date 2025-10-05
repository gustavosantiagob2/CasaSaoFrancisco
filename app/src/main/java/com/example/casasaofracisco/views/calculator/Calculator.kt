package com.example.casasaofracisco.views.calculator

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.casasaofracisco.models.calculator.CalculatorActions
import com.example.casasaofracisco.models.calculator.CalculatorActions.Back
import com.example.casasaofracisco.models.calculator.CalculatorActions.Number
import com.example.casasaofracisco.models.calculator.CalculatorState
import com.example.casasaofracisco.models.navigation.RoutScreen
import com.example.casasaofracisco.utils.formatValueToReal
import com.example.casasaofracisco.utils.toBrazilianCurrency
import com.example.casasaofracisco.views.components.button.ButtonDefault
import com.example.casasaofracisco.views.components.button.CalculatorButton
import com.example.casasaofracisco.views.components.calculatorComp.RowNumberCalculator
import java.math.BigDecimal

@Composable
fun Calculator(
    state: CalculatorState,
    modifier: Modifier,
    onAction: (CalculatorActions) -> Unit,
    navController : NavHostController
) {

    val totallyValue = remember(state.number1, state.operation) {
        formatValueToReal(state.number1 + (state.operation?.symbol ?: "") )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 10.dp, end = 10.dp),
    ) {
        ConstraintLayout{
            val (valeu, column, row) = createRefs()

            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp)
                    .height(100.dp)
                    .constrainAs(valeu) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    },
                text = BigDecimal(state.number1).toBrazilianCurrency(),
                textAlign = TextAlign.Start,
                fontWeight = FontWeight(300),
                color = Color.Black,
                maxLines = 1,
                fontSize = 48.sp,
            )

            Column(
                modifier = Modifier
                    .constrainAs(column) {
                        top.linkTo(valeu.bottom, margin = 150.dp)
                    },
                verticalArrangement = Arrangement.spacedBy(28.dp)
            ) {
                RowNumberCalculator(
                    symbol1 = "1",
                    onAction1 = { onAction(Number(1)) },
                    symbol2 = "2",
                    onAction2 = { onAction(Number(2)) },
                    symbol3 = "3",
                    onAction3 = { onAction(Number(3)) },
                    state = CalculatorState(),
                )
                RowNumberCalculator(
                    symbol1 = "4",
                    onAction1 = { onAction(Number(4)) },
                    symbol2 = "5",
                    onAction2 = { onAction(Number(5)) },
                    symbol3 = "6",
                    onAction3 = { onAction(Number(6)) },
                    state = CalculatorState(),
                )
                RowNumberCalculator(
                    symbol1 = "7",
                    onAction1 = { onAction(Number(7)) },
                    symbol2 = "8",
                    onAction2 = { onAction(Number(8)) },
                    symbol3 = "9",
                    onAction3 = { onAction(Number(9)) },
                    state = CalculatorState(),
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .clip(CircleShape)
                            .then(modifier)
                            .padding(start = 20.dp)
                    ) {
                        IconButton(
                            onClick = { onAction(Number(11)) }
                        ) {
                            Image(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = Icons.Rounded.Add.toString(),
                            )
                        }
                    }
                    CalculatorButton(
                        symbol = "0",
                        modifier = Modifier
                            .width(100.dp)
                            .height(50.dp),
                        onclick = { onAction(Number(0)) }
                    )

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .clip(CircleShape)
                            .then(modifier)
                            .padding(end = 20.dp)
                            .width(55.dp)
                    ) {
                        IconButton(
                            onClick = { onAction(Back) }
                        ) {
                            Image(
                                imageVector = Icons.Rounded.ArrowBackIosNew,
                                contentDescription = Icons.Rounded.ArrowBackIosNew.toString(),
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .constrainAs(row) {
                        top.linkTo(column.bottom, margin = 100.dp)
                    },
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                ButtonDefault(
                    text = "Calcular Taxa",
                    iconRes = null
                ) {}
                Spacer(modifier = Modifier.weight(1F))
                ButtonDefault(
                    text = "Cobrar pagamento",
                    iconRes = null,
                    oncClick ={
                        navController.navigate("${RoutScreen.TypePayment.rout}/${BigDecimal(state.number1).toBrazilianCurrency()}")
                    }
                )
            }

        }
    }
}

@Preview(apiLevel = 34)
@Composable
private fun CalculatorPreview() {
    val navController = rememberNavController()
    Calculator(
        state = CalculatorState(),
        modifier = Modifier,
        onAction = {},
        navController = navController,
    )
}