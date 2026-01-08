package com.procalc.app.logic

import java.util.Stack
import kotlin.math.pow
import kotlin.math.sqrt

/**
 * A custom Math Evaluator handling PEMDAS, Brackets, Power, Sqrt.
 * Uses Shunting Yard Algorithm + RPN Evaluator.
 */
object MathEvaluator {

    fun evaluate(expression: String): Double {
        val tokens = tokenize(expression)
        val rpn = shuntingYard(tokens)
        return calculateRPN(rpn)
    }

    private fun tokenize(expression: String): List<String> {
        val tokens = mutableListOf<String>()
        var numberBuffer = StringBuilder()

        var i = 0
        while (i < expression.length) {
            val char = expression[i]

            if (char.isDigit() || char == '.') {
                numberBuffer.append(char)
            } else {
                if (numberBuffer.isNotEmpty()) {
                    tokens.add(numberBuffer.toString())
                    numberBuffer = StringBuilder()
                }

                // Handle 'sqrt' keyword
                if (expression.startsWith("sqrt", i)) {
                    tokens.add("sqrt")
                    i += 3 // Skip 'sqr', loop increment handles 't'
                } else {
                    tokens.add(char.toString())
                }
            }
            i++
        }
        if (numberBuffer.isNotEmpty()) {
            tokens.add(numberBuffer.toString())
        }
        return tokens
    }

    private fun shuntingYard(tokens: List<String>): List<String> {
        val outputQueue = mutableListOf<String>()
        val operatorStack = Stack<String>()

        val precedence = mapOf(
            "+" to 1, "-" to 1,
            "*" to 2, "/" to 2, "%" to 2,
            "^" to 3, "sqrt" to 3
        )

        for (token in tokens) {
            if (token.toDoubleOrNull() != null) {
                outputQueue.add(token)
            } else if (token == "sqrt") {
                operatorStack.push(token)
            } else if (token == "(") {
                operatorStack.push(token)
            } else if (token == ")") {
                while (operatorStack.isNotEmpty() && operatorStack.peek() != "(") {
                    outputQueue.add(operatorStack.pop())
                }
                if (operatorStack.isNotEmpty()) operatorStack.pop() // Pop '('
                if (operatorStack.isNotEmpty() && operatorStack.peek() == "sqrt") {
                    outputQueue.add(operatorStack.pop())
                }
            } else {
                // Operator
                while (operatorStack.isNotEmpty() && operatorStack.peek() != "(" &&
                    (precedence[operatorStack.peek()] ?: 0) >= (precedence[token] ?: 0)
                ) {
                    outputQueue.add(operatorStack.pop())
                }
                operatorStack.push(token)
            }
        }

        while (operatorStack.isNotEmpty()) {
            outputQueue.add(operatorStack.pop())
        }

        return outputQueue
    }

    private fun calculateRPN(rpn: List<String>): Double {
        val stack = Stack<Double>()

        for (token in rpn) {
            val num = token.toDoubleOrNull()
            if (num != null) {
                stack.push(num)
            } else {
                if (token == "sqrt") {
                    if (stack.isEmpty()) throw IllegalArgumentException("Invalid Format")
                    stack.push(sqrt(stack.pop()))
                } else {
                    if (stack.size < 2) throw IllegalArgumentException("Invalid Format")
                    val b = stack.pop()
                    val a = stack.pop()
                    val res = when (token) {
                        "+" -> a + b
                        "-" -> a - b
                        "*" -> a * b
                        "/" -> a / b
                        "%" -> a * (b / 100.0) // Percentage behavior: 50 + 10% -> 50 + 5
                        "^" -> a.pow(b)
                        else -> 0.0
                    }
                    stack.push(res)
                }
            }
        }
        return if (stack.isNotEmpty()) stack.pop() else 0.0
    }
}