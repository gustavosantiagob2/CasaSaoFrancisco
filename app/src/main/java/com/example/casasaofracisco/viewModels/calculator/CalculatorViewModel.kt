package com.example.casasaofracisco.viewModels.calculator

import android.annotation.SuppressLint
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.casasaofracisco.models.calculator.CalculatorActions
import com.example.casasaofracisco.models.calculator.CalculatorOperation
import com.example.casasaofracisco.models.calculator.CalculatorState

class CalculatorViewModel: ViewModel() {

    var  state by mutableStateOf(CalculatorState())
        private set

    fun onAction(action: CalculatorActions){
        when(action){
            is CalculatorActions.Number -> enterNumber(action.number)
            is CalculatorActions.Back -> enterBack(state.number1)
            is CalculatorActions.Operation -> enterOperation(action.operation)
        }
    }

    private fun enterOperation(operation: CalculatorOperation) {
        if (state.number1.isNotBlank()){
            state = state.copy(operation = operation)
        }
    }


    private fun enterBack(number: String) {
        when{
            number.isNotBlank() or number.isNotEmpty() -> state =
                state.copy(
                    number1 = number.dropLast(1)
                )
        }
    }

    @SuppressLint("DefaultLocale")
    private fun enterNumber(number: Int) {
        if(state.operation == null){
            if(state.number1.length >= MAX_NUM_LENGTH){
                return
            }
            state = state.copy(
                number1 =   state.number1 + number
            )

            if(state.number2.length >= MAX_NUM_LENGTH){
                return
            }
            state = state.copy(
                number2 = state.number2 + number
            )
        }
    }

    companion object{
        private const val MAX_NUM_LENGTH = 8

    }

}