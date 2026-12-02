package seminar5

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class Task09Test {
    @Test fun `изначально пустой журнал принимает записи разных типов`() {
        val points = EventLog<Int>()
        val notes = EventLog<String>()
        assertTrue(points.snapshot().isEmpty())
        assertTrue(notes.snapshot().isEmpty())
        points.record(7)
        notes.record("Начали")
        assertEquals(listOf(7), points.snapshot())
        assertEquals(listOf("Начали"), notes.snapshot())
    }

    @Test fun `снимок сохраняет порядок и не меняется от новых записей`() {
        val log = EventLog<Int>()
        log.record(7)
        log.record(9)
        val before = log.snapshot()
        log.record(7)
        assertEquals(listOf(7, 9), before)
        assertEquals(listOf(7, 9, 7), log.snapshot())
    }

    @Test fun `два журнала одного типа независимы`() {
        val a = EventLog<String>()
        val b = EventLog<String>()
        a.record("Старт")
        assertTrue(b.snapshot().isEmpty())
        b.record("Финиш")
        assertEquals(listOf("Старт"), a.snapshot())
        assertEquals(listOf("Финиш"), b.snapshot())
    }
}
