package com.example.casasaofracisco.views.components.calculatorComp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.casasaofracisco.models.calculator.CalculatorState
import com.example.casasaofracisco.views.components.button.CalculatorButton

@Composable
fun RowNumberCalculator(
    symbol1 : String,
    onAction1: () -> Unit,
    symbol2 : String,
    onAction2: () -> Unit,
    symbol3 : String,
    onAction3: () -> Unit,
    state: CalculatorState
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        CalculatorButton(
            symbol = symbol1,
            modifier = Modifier
                .weight(1f),
            onclick = { onAction1() }
        )
        CalculatorButton(
            symbol = symbol2,
            modifier = Modifier
                .weight(1f),
            onclick = { onAction2() }
        )
        CalculatorButton(
            symbol = symbol3,
            modifier = Modifier
                .weight(1f),
            onclick = { onAction3() }
        )
    }
}

@Preview
@Composable
private fun RowNumberCalculatorPreview() {
    RowNumberCalculator(
        symbol1 = "1",
        onAction1 = {},
        symbol2 = "2",
        onAction2 = {},
        symbol3 = "3",
        onAction3 = {},
        state = CalculatorState(),
   )
}