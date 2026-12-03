package seminar5

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Task10Test {
    @Test fun `читает Int как Number и пишет в Any не меняя источник`() {
        val source = mutableListOf(9, 7, 9)
        val destination = mutableListOf<Any>("Квиз")
        appendEntries<Number>(source, destination)
        assertEquals(listOf<Any>("Квиз", 9, 7, 9), destination)
        assertEquals(listOf(9, 7, 9), source)
    }

    @Test fun `подходит для строк и сохраняет старые записи`() {
        val destination = mutableListOf("Начали")
        appendEntries(mutableListOf("Перерыв", "Финиш"), destination)
        assertEquals(listOf("Начали", "Перерыв", "Финиш"), destination)
    }

    @Test fun `пустой источник не меняет приёмник`() {
        val destination = mutableListOf<Number>(11)
        appendEntries<Number>(mutableListOf<Int>(), destination)
        assertEquals(listOf<Number>(11), destination)
    }
}
