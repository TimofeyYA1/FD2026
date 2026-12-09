package homework5

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class OpenClubsTest {
    @Test
    fun `оставляет только положительные остатки и сохраняет пары`() {
        val remaining = mutableMapOf("Роботы" to 0, "Шахматы" to 2, "Медиа" to 1)
        assertEquals(mapOf("Шахматы" to 2, "Медиа" to 1), openClubs(remaining))
        assertEquals(mapOf("Роботы" to 0, "Шахматы" to 2, "Медиа" to 1), remaining)
    }

    @Test
    fun `при нулевых остатках ответ пуст`() {
        assertTrue(openClubs(mapOf("Роботы" to 0, "Медиа" to 0)).isEmpty())
    }

    @Test
    fun `пустая карта остаётся пустой`() {
        assertTrue(openClubs(emptyMap()).isEmpty())
    }
}
