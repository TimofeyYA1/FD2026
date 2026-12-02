package seminar5

import java.io.ByteArrayOutputStream
import java.io.PrintStream
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class Task11Test {
    @Test fun `toString возвращает номер и имя без перевода строки`() {
        assertEquals("3. Ян", StartEntry(3, "Ян").toString())
    }

    @Test fun `очищает имена добавляет опоздавшего и нумерует по порядку`() {
        val raw = mutableListOf("  Ира ", " ", "Лев", "Ира", "\t")
        val before = raw.toList()
        assertEquals(
            listOf(StartEntry(1, "Ира"), StartEntry(2, "Лев"), StartEntry(3, "Ян")),
            buildStartList(raw, " Ян "),
        )
        assertEquals(before, raw)
    }

    @Test fun `уже записанного участника повторно не добавляет и сохраняет регистр`() {
        val entries = buildStartList(listOf("Ира", "ира", "  Ира"), " Ира ")
        assertEquals(listOf(StartEntry(1, "Ира"), StartEntry(2, "ира")), entries)
    }

    @Test fun `обрабатывает пустой черновик и пустое имя опоздавшего`() {
        assertTrue(buildStartList(listOf("", "  "), "\t").isEmpty())
        assertEquals(listOf(StartEntry(1, "Ян")), buildStartList(emptyList(), " Ян "))
    }

    @Test fun `печатает готовые строки в порядке записей`() {
        val entries = listOf(StartEntry(2, "Лев"), StartEntry(1, "Ира"))
        assertEquals("2. Лев${System.lineSeparator()}1. Ира${System.lineSeparator()}", captureOutput {
            printStartList(entries)
        })
    }

    @Test fun `пустой список ничего не печатает`() {
        assertEquals("", captureOutput { printStartList(emptyList()) })
    }

    private fun captureOutput(action: () -> Unit): String {
        val out = ByteArrayOutputStream()
        val original = System.out
        PrintStream(out, true, Charsets.UTF_8).use { stream ->
            try {
                System.setOut(stream)
                action()
            } finally {
                System.setOut(original)
            }
        }
        return out.toString(Charsets.UTF_8)
    }
}
