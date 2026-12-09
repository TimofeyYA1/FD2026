package homework5

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class FindClubByKeyTest {
    @Test
    fun `работает с названиями и выбирает первое предпочтение`() {
        assertEquals("Роботы", findClubByKey(listOf("Роботы", "Медиа"), mapOf("Роботы" to 1, "Медиа" to 4)))
    }

    @Test
    fun `работает с числовыми ID и пропускает недоступные`() {
        assertEquals(202, findClubByKey(listOf(999, 101, 202), mapOf(101 to 0, 202 to 1)))
    }

    @Test
    fun `нет доступных числовых ID`() {
        assertNull(findClubByKey(listOf(101, 202), mapOf(101 to 0)))
    }
}
