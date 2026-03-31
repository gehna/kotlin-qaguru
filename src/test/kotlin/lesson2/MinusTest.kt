package lesson2

import io.kotest.matchers.shouldBe
import io.qameta.allure.Feature
import io.qameta.allure.Story
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Tags
import org.junit.jupiter.api.Test

@Feature("Calculator operations")
@Story("Minus operation test")
@Tags(Tag("regression"), Tag("minus"), Tag("calculator"))
class MinusTest {

    @Test
    @DisplayName("Minus operation test")
    fun testMinusOfTwoNumbers() {
        val a = 10
        val b = 2

        val expectedMinus = 8
        val actualMinus = a - b

        expectedMinus shouldBe actualMinus
    }

}