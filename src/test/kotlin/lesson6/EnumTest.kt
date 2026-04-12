package lesson6

import io.kotest.matchers.equality.shouldBeEqualUsingFields
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class EnumTest {
    val defaultStudent: Student = Student(
        name = "Default Person",
        age = 999,
        height = 888.0,
        weight = 777.0,
        grade = Grades.C
    )

    @Test
    @DisplayName("Сравнение Student: целиком и по полям с defaultStudent")
    fun enumTestCompareStudents() {
        val person1 = Student(
            name = "Gennadiy",
            age = 39,
            height = 175.0,
            weight = 82.0,
            grade = Grades.A
        )

        // Целиком: data class — equals по всем полям; copy() даёт такого же студента
        defaultStudent.copy() shouldBe defaultStudent

        val likeDefault = Student(
            name = "Default Person",
            age = 999,
            height = 888.0,
            weight = 777.0,
            grade = Grades.C
        )
        likeDefault shouldBe defaultStudent

        // Частично: person1 и defaultStudent — разные объекты, сравниваем поля попарно
        person1 shouldNotBe defaultStudent

        person1.name shouldNotBe defaultStudent.name
        person1.age shouldNotBe defaultStudent.age
        person1.height shouldNotBe defaultStudent.height
        person1.weight shouldNotBe defaultStudent.weight

        person1.name shouldBe "Gennadiy"
        person1.age shouldBe 39
        defaultStudent.age shouldBe 999

        // Kotest: сравнение по полям, исключая выбранные
        val sameScoresDifferentProfile = defaultStudent.copy(
            name = "Gennadiy",
            age = 39,
            grade = Grades.A
        )
        sameScoresDifferentProfile shouldBeEqualUsingFields {
            excludedProperties = setOf(Student::name, Student::age, Student::grade)
            defaultStudent
        }
    }

    @Test
    @DisplayName("Заполнение Student полями из enum Grades")
    fun enumTestStudentFill() {
        val level = Grades.B

        val filledStudent = Student(
            name = "Filled Student",
            age = 20,
            height = 172.5,
            weight = 68.0,
            grade = level
        )

        filledStudent.grade shouldBe Grades.B
    }
}

data class Student(
    val name: String,
    val age: Int,
    val height: Double,
    val weight: Double,
    val grade: Grades
)

enum class Grades(val mark: String) {
    A("THE HIGHEST GRADE"),
    B("THE EVERAGE GRADE"),
    C("THE LOWEST GRADE")
}
