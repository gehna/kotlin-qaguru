package lesson4

import io.kotest.matchers.shouldBe
import io.qameta.allure.Description
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test


class SomeScopeTests {

    @Test
    @DisplayName("Elvis ?: + let scope")
    @Description("Обработка NULL через Elvis в let")
    fun testElvisWithLetFunction() {
        val user = User(1, "John", null, null)

        user.let { u ->
            // Elvis ?: внутри let scope
            val safeEmail = u.email ?: run {
                println("email NULL → 'no-email@domain.com'")
                "no-email@domain.com"
            }
            val safeAge = u.age ?: run {
                println("age NULL → 18")
                18
            }

            // Проверяем изменённый объект
            safeEmail shouldBe "no-email@domain.com"
            safeAge shouldBe 18
        }
    }

    @Test
    @DisplayName("also scope + Elvis")
    @Description("Проверка через also scope")
    fun testElvisWithAlsoFuntrion() {
        val user = User(3, "Bob", null, null)

        user.also { u ->
            val safeEmail = u.email ?: "no-email@domain.com"
            val safeAge = u.age ?: 18

            println("Обработано: email='$safeEmail', age=$safeAge")

            // Проверяем изменённые значения
            safeEmail shouldBe "no-email@domain.com"
            safeAge shouldBe 18
        }
    }
}

data class User(
    val id: Int,
    val name: String,
    val email: String?,  // NULL поле
    val age: Int?        // NULL поле
)