package seminar5

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class Task08Test {
    @Test fun `сортирует только нужный отрезок и поздние баллы не теряя повторы`() {
        val scores = mutableListOf(8, 9, 4, 7)
        val late = mutableListOf(6, 4)
        assertEquals(listOf(4, 4, 6, 9), previewScores(scores, 1, 3, late))
        assertEquals(listOf(8, 9, 4, 7), scores)
        assertEquals(listOf(6, 4), late)
    }

    @Test fun `черновик не связан с исходными коллекциями`() {
        val scores = mutableListOf(9, 4)
        val late = mutableListOf(6)
        val preview = previewScores(scores, 0, scores.size, late)
        scores[0] = 100
        scores.clear()
        late.add(10)
        assertEquals(listOf(4, 6, 9), preview)
    }

    @Test fun `для пустого отрезка остаются поздние баллы`() {
        val late = Iterable { listOf(6, 4, 4).iterator() }
        assertEquals(listOf(4, 4, 6), previewScores(listOf(9, 5), 1, 1, late))
    }

    @Test fun `пустые входы дают пустое табло`() {
        assertTrue(previewScores(emptyList(), 0, 0, emptyList()).isEmpty())
    }
}
