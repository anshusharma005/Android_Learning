package com.example.androidlearning.scope_functions

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ScopeFunctionTest {
    @Test
    fun testScopeFunctions() {
        val scope = ScopeFunction()
        println("apply -> ${scope.applyReturnsCurrentObject()}")
        scope.alsoForSideEffect()
        val result = scope.restScopeFunction()
        println("rest -> $result")

        assertEquals("Test", result.first)
        assertEquals("User #9 is Updated Anshu", result.second)
        assertEquals(90, result.third)
    }
}