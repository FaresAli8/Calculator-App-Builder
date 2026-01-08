package com.procalc.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.procalc.app.logic.MathEvaluator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.DecimalFormat

data class CalculatorState(
    val expression: String = "",
    val result: String = "",
    val history: List<String> = emptyList()
)

class CalculatorViewModel : ViewModel() {
    private val _state = MutableStateFlow(CalculatorState())
    val state: StateFlow<CalculatorState> = _state.asStateFlow()

    private val decimalFormat = DecimalFormat("#.#########")

    fun onAction(action: CalculatorAction) {
        when (action) {
            is CalculatorAction.Number -> append(action.number)
            is CalculatorAction.Operator -> append(action.operator)
            is CalculatorAction.Clear -> clear()
            is CalculatorAction.Delete -> delete()
            is CalculatorAction.Calculate -> calculate()
            is CalculatorAction.ClearHistory -> clearHistory()
            is CalculatorAction.UseHistoryItem -> {
                _state.value = _state.value.copy(expression = action.item.substringAfter("= ").trim())
            }
        }
    }

    private fun append(str: String) {
        _state.value = _state.value.copy(
            expression = _state.value.expression + str
        )
    }

    private fun clear() {
        _state.value = _state.value.copy(
            expression = "",
            result = ""
        )
    }

    private fun delete() {
        if (_state.value.expression.isNotEmpty()) {
            _state.value = _state.value.copy(
                expression = _state.value.expression.dropLast(1)
            )
        }
    }

    private fun clearHistory() {
        _state.value = _state.value.copy(history = emptyList())
    }

    private fun calculate() {
        val expr = _state.value.expression
        if (expr.isBlank()) return

        try {
            // Replace visual symbols with math symbols
            val sanitizedExpr = expr
                .replace("×", "*")
                .replace("÷", "/")
                .replace("√", "sqrt")

            val resultDouble = MathEvaluator.evaluate(sanitizedExpr)
            val resultStr = decimalFormat.format(resultDouble)

            val historyItem = "$expr = $resultStr"
            val newHistory = listOf(historyItem) + _state.value.history

            _state.value = _state.value.copy(
                result = resultStr,
                history = newHistory
            )
        } catch (e: Exception) {
            _state.value = _state.value.copy(result = "Error")
        }
    }
}

sealed class CalculatorAction {
    data class Number(val number: String) : CalculatorAction()
    data class Operator(val operator: String) : CalculatorAction()
    object Clear : CalculatorAction()
    object Delete : CalculatorAction()
    object Calculate : CalculatorAction()
    object ClearHistory : CalculatorAction()
    data class UseHistoryItem(val item: String) : CalculatorAction()
}