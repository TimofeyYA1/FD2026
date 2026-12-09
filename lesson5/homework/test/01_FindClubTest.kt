package homework5

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class FindClubTest {
    @Test
    fun `порядок предпочтений важнее количества мест и порядка ключей`() {
        assertEquals("Роботы", findClub(listOf("Роботы", "Шахматы"), mapOf("Шахматы" to 2, "Роботы" to 1)))
    }

    @Test
    fun `пропускает неизвестный кружок и кружок без мест`() {
        val seats = mutableMapOf("Роботы" to 0, "Медиа" to 2)
        val preferences = mutableListOf("Театр", "Роботы", "Медиа")
        assertEquals("Медиа", findClub(preferences, seats))
        assertEquals(mapOf("Роботы" to 0, "Медиа" to 2), seats)
        assertEquals(listOf("Театр", "Роботы", "Медиа"), preferences)
    }

    @Test
    fun `нет подходящих кружков`() {
        assertNull(findClub(listOf("Роботы", "Театр"), mapOf("Роботы" to 0)))
    }

    @Test
    fun `нет предпочтений`() {
        assertNull(findClub(emptyList(), mapOf("Медиа" to 1)))
    }
}
