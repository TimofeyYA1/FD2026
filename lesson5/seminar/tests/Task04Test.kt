package seminar5

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotSame
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class Task04Test {
    @Test fun `копия игрока имеет отдельный список баллов`() {
        val player = Player(17, mutableListOf(7, 9))
        val copy = copyElement(player)

        assertEquals(player, copy)
        assertNotSame(player, copy)
        assertNotSame(player.scores, copy.scores)

        player.scores.add(10)
        assertEquals(listOf(7, 9), copy.scores)
        copy.scores.clear()
        assertEquals(listOf(7, 9, 10), player.scores)
    }

    @Test fun `снимок не зависит от состава и баллов исходного игрока`() {
        val player = Player(17, mutableListOf(7, 9))
        val list = mutableListOf(player)
        val snapshot = snapshotList(list, ::copyElement)
        assertEquals(listOf(player), list)

        player.scores.add(10)
        list.clear()

        assertEquals(listOf(Player(17, mutableListOf(7, 9))), snapshot)
    }

    @Test fun `правило вызывается один раз для каждого элемента по порядку`() {
        val list = mutableListOf("Лев", "Ира", "Лев")
        val seen = mutableListOf<String>()
        val snapshot = snapshotList(list) {
            seen.add(it)
            it.lowercase()
        }

        assertEquals(listOf("Лев", "Ира", "Лев"), seen)
        assertEquals(seen, list)
        assertEquals(listOf("лев", "ира", "лев"), snapshot)
        assertNotSame(list, snapshot)
    }

    @Test fun `пустой список не вызывает правило копирования`() {
        val snapshot = snapshotList(emptyList<Int>()) { error("Список пуст") }
        assertTrue(snapshot.isEmpty())
    }
}
