package com.example.myapplication

class WealthManager(private val k: Double) {

    fun calculateSavings(income: Double, expenses: Double): Double {
        return (income - expenses) * k/100
    }
}
