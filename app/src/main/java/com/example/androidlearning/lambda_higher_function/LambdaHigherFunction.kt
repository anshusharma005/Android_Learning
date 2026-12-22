package com.example.androidlearning.lambda_higher_function

class LambdaHigherFunction {
    private val name : String by lazy {
        "Anshu"
    }

    // lambda function - function without name
    fun lambdaFunction(): Int {
        val sum = { a: Int, b: Int ->
            a + b
        }

        return sum(10, 20)
    }

    //higher order function - function that accepts or returns a function
    fun higherOrderFunction(callback: (Int, Int) -> Int): Int {
        val a = 10
        val b = 30 * 2
        return callback(a, b)
    }
}