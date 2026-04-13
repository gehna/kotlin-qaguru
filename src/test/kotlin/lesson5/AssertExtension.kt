package lesson5

import io.kotest.matchers.ints.shouldBeGreaterThanOrEqual
import io.kotest.matchers.shouldBe

class AssertExtension {
    companion object {
        private val phoneCharsPattern = Regex("""^[+0-9()\s.\-]+$""")

        /**
         * Свой ассерт: строка похожа на номер телефона (достаточно цифр, допустимые символы).
         */
        fun String.shouldBePhoneNumber() {
            val trimmed = this.trim()
            trimmed.isNotEmpty() shouldBe true
            trimmed.matches(phoneCharsPattern) shouldBe true
            trimmed.count { it.isDigit() } shouldBeGreaterThanOrEqual 10
        }

        /**
         * Свой ассерт: все буквы в строке — в верхнем регистре (цифры и знаки не мешают).
         */
        fun String.shouldBeUpperCaseText() {
            val trimmed = this.trim()
            trimmed.isNotEmpty() shouldBe true
            trimmed.all { !it.isLetter() || it.isUpperCase() } shouldBe true
        }
    }
}
