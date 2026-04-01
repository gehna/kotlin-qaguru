package lesson3

import io.kotest.assertions.asClue
import io.kotest.assertions.shouldFail
import io.kotest.matchers.collections.shouldBeEmpty
import io.kotest.matchers.collections.shouldContain
import io.kotest.matchers.collections.shouldContainExactly
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.collections.shouldNotBeEmpty
import io.kotest.matchers.ints.shouldBeExactly
import io.kotest.matchers.ints.shouldBeGreaterThan
import io.kotest.matchers.shouldBe
import io.qameta.allure.Description
import io.qameta.allure.Feature
import io.qameta.allure.Story
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test

@Feature("Array Validation")
@Story("Empty and First Element Checks")
@Tag("array")
class ArrayTest {
    // 1. Массив пустой
    @Test
    @DisplayName("Пустой массив")
    @Description("Проверяет что emptyArray() пустой через Kotest функции")
    fun testEmptyArrayValidation() {
        val emptyArray = emptyArray<String>()

        emptyArray.shouldBeEmpty()           // Kotest: shouldBeEmpty()
        emptyArray.shouldHaveSize(0)         // Kotest: shouldHaveSize()
        emptyArray.size shouldBeExactly 0    // Kotest: shouldBeExactly()
    }

    // 2. Массив НЕ пустой
    @Test
    @DisplayName("Массив НЕ пустой")
    @Description("Проверяет что массив с элементами не пустой")
    fun testNonEmptyArrayValidation() {
        val fruits = arrayOf("apple", "banana", "cherry")

        fruits.shouldNotBeEmpty()            // Kotest: shouldNotBeEmpty()
        fruits.shouldHaveSize(3)
        fruits.size shouldBeExactly 3
    }

    // 3. Первый элемент массива
    @Test
    @DisplayName("Первый элемент массива")
    @Description("Достаёт первый элемент и проверяет значение через Kotest")
    fun testFirstElementExtraction() {
        val numbers = arrayOf(10, 20, 30, 40)

        numbers.first() shouldBe 10                  // Kotest: shouldBe
        numbers.first().asClue {                    // Kotest: asClue (цепочка проверок)
            it shouldBeExactly 10
            it.shouldBeGreaterThan(0)
        }
    }

    // 4. Полезные Kotest методы (IDE покажет при colors.)
    @Test
    @DisplayName("Kotest функции для массивов")
    @Description("Демонстрация автокомплита Kotest функций")
    fun testKotestFunction() {
        val colors = arrayOf("red", "green", "blue")

        // Выпадашка покажет: shouldBeEmpty(), shouldContain(), first()...
        colors.shouldContainExactly("red", "green", "blue")
        colors[0] shouldBe "red"

        // shouldFail для негативных тестов
        shouldFail {
            colors.shouldContain("yellow")
        }
    }
}
