package homework5

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class SeatConsistencyTest {
    @Test fun `считает каждого ученика и не меняет входные карты`() {
        val limits = mutableMapOf("Роботы" to 2, "Шахматы" to 1, "Медиа" to 3)
        val assigned = mutableMapOf("Ира" to "Роботы", "Лев" to "Роботы", "Ян" to "Шахматы")
        val remaining = mutableMapOf("Медиа" to 3, "Шахматы" to 0, "Роботы" to 0)
        assertTrue(hasConsistentSeats(limits, assigned, remaining))
        assertEquals(mapOf("Роботы" to 2, "Шахматы" to 1, "Медиа" to 3), limits)
        assertEquals(mapOf("Ира" to "Роботы", "Лев" to "Роботы", "Ян" to "Шахматы"), assigned)
        assertEquals(mapOf("Медиа" to 3, "Шахматы" to 0, "Роботы" to 0), remaining)
    }

    @Test fun `отклоняет слишком большой или слишком маленький остаток`() {
        val limits = mapOf("Роботы" to 3)
        val assigned = mapOf("Ира" to "Роботы")
        assertFalse(hasConsistentSeats(limits, assigned, mapOf("Роботы" to 3)))
        assertFalse(hasConsistentSeats(limits, assigned, mapOf("Роботы" to 1)))
    }

    @Test fun `не пропускает отрицательный остаток даже если сумма сходится`() {
        assertFalse(hasConsistentSeats(mapOf("Роботы" to 0), mapOf("Ира" to "Роботы"), mapOf("Роботы" to -1)))
    }

    @Test fun `отклоняет пропавший кружок даже если лимит нулевой`() {
        assertFalse(hasConsistentSeats(mapOf("Роботы" to 0), emptyMap(), emptyMap()))
    }

    @Test fun `отклоняет лишний кружок в остатках`() {
        assertFalse(hasConsistentSeats(emptyMap(), emptyMap(), mapOf("Роботы" to 0)))
    }

    @Test fun `отклоняет запись в неизвестный кружок`() {
        val limits = mapOf("Роботы" to 1)
        assertFalse(hasConsistentSeats(limits, mapOf("Ира" to "Театр"), limits))
    }

    @Test fun `без кружков и записей проверка проходит`() {
        assertTrue(hasConsistentSeats(emptyMap(), emptyMap(), emptyMap()))
    }
}
