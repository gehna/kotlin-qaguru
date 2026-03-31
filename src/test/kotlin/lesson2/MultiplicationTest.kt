package lesson2

import io.kotest.matchers.shouldBe
import io.qameta.allure.Feature
import io.qameta.allure.Story
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Tags
import org.junit.jupiter.api.Test

@Feature("Calculator operations")
@Story("Multiplication operation test")
@Tags(Tag("regression"), Tag("multiplication"), Tag("calculator"))
class MultiplicationTest {

    @Test
    @DisplayName("Multiplication operation test")
    fun testMultiplicationOfTwoNumbers() {
        val a = 10
        val b = 2

        val expectedMultiplication = 20
        val actualMultiplication = a * b

        expectedMultiplication shouldBe actualMultiplication
    }
}