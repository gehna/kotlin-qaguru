package lesson5

import io.kotest.assertions.shouldFail
import lesson5.AssertExtension.Companion.shouldBePhoneNumber
import lesson5.AssertExtension.Companion.shouldBeUpperCaseText
import io.qameta.allure.Description
import io.qameta.allure.Feature
import io.qameta.allure.Story
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test



@Feature("Функции расширения")
@Story("Свои ассерты через extension")
@Tag("Extension")
class ExtensionFunctionTest {

    @Test
    @DisplayName("shouldBePhoneNumber: допустимые форматы")
    @Description("Проверка номера через extension-ассерт")
    fun validPhoneNumbersPass() {
        "+7 (999) 123-45-67".shouldBePhoneNumber()
        "+79991234567".shouldBePhoneNumber()
        "8 999 123 45 67".shouldBePhoneNumber()
    }

    @Test
    @DisplayName("shouldBePhoneNumber: невалидные строки")
    @Description("Негативный сценарий — shouldFail")
    fun invalidPhoneNumbersFail() {
        shouldFail { "no-phone".shouldBePhoneNumber() }
        shouldFail { "12345".shouldBePhoneNumber() }
        shouldFail { "".shouldBePhoneNumber() }
    }

    @Test
    @DisplayName("shouldBeUpperCaseText: верхний регистр")
    @Description("Текст в UPPER_CASE проходит проверку")
    fun upperCaseTextPasses() {
        "HELLO".shouldBeUpperCaseText()
        "UPPER_CASE 123".shouldBeUpperCaseText()
        "АБВ".shouldBeUpperCaseText()
    }

    @Test
    @DisplayName("shouldBeUpperCaseText: смешанный или нижний регистр")
    @Description("Негативный сценарий для extension-ассерта")
    fun nonUpperCaseTextFails() {
        shouldFail { "Hello".shouldBeUpperCaseText() }
        shouldFail { "lower".shouldBeUpperCaseText() }
        shouldFail { "".shouldBeUpperCaseText() }
    }
}
