package com.liuyuanhai.unittest

import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        println("==========> 开始测试 addition_isCorrect")
        val result = 2 + 2
        println("==========> result = $result")
        assertEquals(4, result)
    }

    @Test
    fun testSomeThing() {
        val c = TestUtil.testAdd(3, 5)
        println("==========> testAdd(3, 5) = $c")
        assertEquals(8, c)
    }
}