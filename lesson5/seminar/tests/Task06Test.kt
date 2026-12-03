package seminar5

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Task06Test {
    @Test fun `считает оба дня хотя бы один день и ровно один день`() {
        val first = mutableListOf(17, 29, 17)
        val second = mutableListOf(29, 42, 42)
        val report = attendanceReport(first, second)
        assertEquals(AttendanceReport(setOf(29), setOf(17, 29, 42), setOf(17, 42)), report)
        assertEquals(listOf(17, 29, 17), first)
        assertEquals(listOf(29, 42, 42), second)
    }

    @Test fun `принимает Iterable который не является списком`() {
        val first = Iterable { listOf(10, 10, 20).iterator() }
        val second = setOf(10, 20)
        assertEquals(AttendanceReport(setOf(10, 20), setOf(10, 20), emptySet()), attendanceReport(first, second))
    }

    @Test fun `пустой день не мешает учитывать другой`() {
        assertEquals(AttendanceReport(emptySet(), setOf(3), setOf(3)), attendanceReport(emptyList(), listOf(3, 3)))
    }

    @Test fun `без отметок всё пусто`() {
        assertEquals(AttendanceReport(emptySet(), emptySet(), emptySet()), attendanceReport(emptyList(), emptyList()))
    }
}
