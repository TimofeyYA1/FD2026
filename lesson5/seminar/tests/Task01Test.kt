package seminar5

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Task01Test {
    @Test fun `удаляет по индексу а не по ID`() {
        val queue = mutableListOf(10, 20, 1, 30)
        assertEquals(20, removeAtOrNull(queue, 1))
        assertEquals(listOf(10, 1, 30), queue)
    }

    @Test fun `удаляет первый и последний элементы`() {
        val queue = mutableListOf(10, 20, 30)
        assertEquals(10, removeAtOrNull(queue, 0))
        assertEquals(30, removeAtOrNull(queue, 1))
        assertEquals(listOf(20), queue)
    }

    @Test fun `некорректные индексы не меняют очередь`() {
        val queue = mutableListOf(10, 20)
        assertNull(removeAtOrNull(queue, -1))
        assertNull(removeAtOrNull(queue, 2))
        assertEquals(listOf(10, 20), queue)
    }

    @Test fun `из пустой очереди нечего удалять`() {
        val empty = mutableListOf<Int>()
        assertNull(removeAtOrNull(empty, 0))
        assertTrue(empty.isEmpty())
    }
}
