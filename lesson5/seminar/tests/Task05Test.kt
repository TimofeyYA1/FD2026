package seminar5

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Task05Test {
    @Test fun `возвращает только края сохраняя их порядок`() {
        val items = mutableListOf("Лев", "Ира", "Анна")
        val result: List<String> = firstAndLast(items)
        assertEquals(listOf("Лев", "Анна"), result)
        assertEquals(listOf("Лев", "Ира", "Анна"), items)
    }

    @Test fun `два одинаковых края не склеиваются`() {
        val result: List<Int> = firstAndLast(listOf(7, 9, 7))
        assertEquals(listOf(7, 7), result)
    }

    @Test fun `единственный элемент возвращается один раз`() {
        assertEquals(listOf("Ира"), firstAndLast(listOf("Ира")))
    }

    @Test fun `пустой список остаётся пустым`() {
        assertTrue(firstAndLast(emptyList<Int>()).isEmpty())
    }

    @Test fun `null на краю не теряется`() {
        assertEquals(listOf(null, 3), firstAndLast(listOf(null, 2, 3)))
    }
}
