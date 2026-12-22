package com.example.androidlearning.lambda_higher_function

import org.junit.Assert.assertEquals
import org.junit.Test


class LambdaHigherFunctionTest {
    @Test
    fun testScopeFunctions() {
        val lambdaHigherFunction = LambdaHigherFunction()

        assertEquals(30, lambdaHigherFunction.lambdaFunction())

        //sum higher order function
        assertEquals(70, lambdaHigherFunction.higherOrderFunction { a, b ->
            a + b
        })

        //subtract higher order function
        assertEquals(-50, lambdaHigherFunction.higherOrderFunction { a, b ->
            a - b
        })
    }
}