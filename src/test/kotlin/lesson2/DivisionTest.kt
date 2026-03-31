package lesson2

import io.kotest.matchers.shouldBe
import io.qameta.allure.Feature
import io.qameta.allure.Story
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Tags
import org.junit.jupiter.api.Test

@Feature("Calculator operations")
@Story("Division operation test")
@Tags(Tag("regression"), Tag("division"), Tag("calculator"))
class DivisionTest {

    @Test
    @DisplayName("Division operation test")
    fun testDivisionOfTwoNumbers() {
        val a = 10
        val b = 2

        val expectedDivision = 5
        val actualDivision = a / b

        expectedDivision shouldBe actualDivision
    }
}