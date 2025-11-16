package com.example.mysimplecal.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

class SimpleCalViewModel: ViewModel() {
    private val _uiState: MutableStateFlow<Variables> = MutableStateFlow(Variables())
    val uiState: StateFlow<Variables> = _uiState.asStateFlow()
    private val operands = listOf("-", "+", "x", "÷")
    private var updatedInput = _uiState.value.inputs

    fun onButtonClick(input: String) {
        try {
            if (operands.contains(updatedInput[updatedInput.length - 1].toString())
                && operands.contains(input)) {
                updatedInput = updatedInput.dropLast(1)
                updatedInput += input
            } else updatedInput = _uiState.value.inputs.plus(input)
        } catch (e: IndexOutOfBoundsException) {
            updatedInput = _uiState.value.inputs.plus(input)
        }
        _uiState.value = Variables(
            updatedInput,
            convertAndCalculate(updatedInput)
        )
    }

    fun backspace() {
        if (_uiState.value.inputs.isNotEmpty()) {
            updatedInput = _uiState.value.inputs.dropLast(1)
            _uiState.value = Variables(
                updatedInput,
                convertAndCalculate(updatedInput)
                )
        }
    }

    fun clear() {
        _uiState.value = Variables("", "")
    }

    private fun convertAndCalculate(variables: String): String {
        var result = ""
        val straightOperands = listOf('(', ')', '-', '+')

        for (x in variables) {
            when(x) {
                in straightOperands -> { result += " $x " }
                '%' -> { result += " / 100 " }
                '÷' -> { result += " / " }
                'x' -> { result += " * " }
                else -> result += x
            }
        }

        return calculate(result)
    }

    private fun calculate(equation: String): String {
        val variables = equation.split(" ").toMutableList()

        if (variables.size == 1) return ""

        while (variables.size > 1) {
            when {
                variables.contains("") -> {
                    val index = variables.indexOf("")
                    variables.removeAt(index)
                }

                variables.contains("/") -> {
                    val index = variables.indexOf("/")
                    if (variables.size - 1 == index) return ""
                    else {
                        val temp = variables[index - 1].toDouble() / variables[index + 1].toDouble()
                        variables[index] = temp.toString()
                        variables.removeAt(index-1)
                        variables.removeAt(index)
                    }
                }

                variables.contains("*") -> {
                    val index = variables.indexOf("*")
                    if (variables.size - 1 == index) return ""
                    else {
                        val temp = variables[index - 1].toDouble() * variables[index + 1].toDouble()
                        variables[index] = temp.toString()
                        variables.removeAt(index - 1)
                        variables.removeAt(index)
                    }
                }

                variables.contains("+") -> {
                    val index = variables.indexOf("+")
                    val temp = try {
                        variables[index - 1].toDouble() + variables[index + 1].toDouble()
                    } catch (e: IndexOutOfBoundsException) {
                        return ""
                    }
                    variables[index] = temp.toString()
                    variables.removeAt(index-1)
                    variables.removeAt(index)
                }

                variables.contains("-") -> {
                    val index = variables.indexOf("-")
                    val temp = try {
                        variables[index - 1].toDouble() - variables[index + 1].toDouble()
                    } catch (e: IndexOutOfBoundsException) {
                        return ""
                    }
                    variables[index] = temp.toString()
                    variables.removeAt(index-1)
                    variables.removeAt(index)
                }
            }
        }

        return doubleOrNot(variables[0])
    }

    private fun doubleOrNot(string: String): String {
        val result = string.split(".")

        return if (result.size > 1) {
            when {
                result[1].toLong() > 0 && result[1].toLong() > 99999L -> {
                    String.format(Locale.getDefault(), "%.5f", string.toDouble())
                }
                result[1].toLong() > 0 -> string
                else -> result[0]
            }
        } else result[0]
    }

    init {
        clear()
    }

}

data class Variables(val inputs: String = "", val result: String = "" )