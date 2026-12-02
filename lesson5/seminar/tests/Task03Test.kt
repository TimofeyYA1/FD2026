package seminar5

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Task03Test {
    @Test fun `сохраняет порядок и одинаковые оценки`() {
        val attempts = listOf(Attempt(17, 7), Attempt(29, 8), Attempt(17, 7), Attempt(17, 3))
        assertEquals(mapOf(17 to listOf(7, 7, 3), 29 to listOf(8)), groupAttempts(attempts))
    }

    @Test fun `одинаковые баллы разных игроков не смешиваются`() {
        val attempts = listOf(Attempt(29, 0), Attempt(17, 0))
        assertEquals(mapOf(29 to listOf(0), 17 to listOf(0)), groupAttempts(attempts))
    }

    @Test fun `не переставляет исходные попытки`() {
        val first = Attempt(29, 8)
        val second = Attempt(17, 3)
        val attempts = mutableListOf(first, second)
        groupAttempts(attempts)
        assertEquals(listOf(first, second), attempts)
    }

    @Test fun `без попыток получается пустая карта`() {
        assertTrue(groupAttempts(emptyList()).isEmpty())
    }
}
