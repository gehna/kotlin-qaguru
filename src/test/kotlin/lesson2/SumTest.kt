package lesson2

import io.kotest.matchers.shouldBe
import io.qameta.allure.Feature
import io.qameta.allure.Story
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Tags
import org.junit.jupiter.api.Test

@Feature("Calculator operations")
@Story("Sum operation test")
@Tags(Tag("regression"), Tag("sum"), Tag("calculator"))
class SumTest {

    @Test
    @DisplayName("Test sum of two numbers")
    fun testSumOfTwoNumbers() {
        val a = 1
        val b = 2

        val expectedSum = 3
        val actualSum = a + b

        expectedSum shouldBe actualSum
    }
}