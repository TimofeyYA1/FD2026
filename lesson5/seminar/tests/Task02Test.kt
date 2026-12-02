package seminar5

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Task02Test {
    @Test fun `меняет ту же команду и не добавляет чужих игроков`() {
        val team = mutableSetOf(10, 20, 30)
        val sameTeam = team
        val checkedIn = mutableSetOf(20, 30, 40)
        assertEquals(setOf(10), keepPresent(team, checkedIn))
        assertEquals(setOf(20, 30), sameTeam)
        assertEquals(setOf(20, 30, 40), checkedIn)
    }

    @Test fun `никто не отметился`() {
        val team = mutableSetOf(10, 20)
        assertEquals(setOf(10, 20), keepPresent(team, emptySet()))
        assertTrue(team.isEmpty())
    }

    @Test fun `отметились все свои`() {
        val team = mutableSetOf(10, 20)
        assertTrue(keepPresent(team, setOf(10, 20, 30)).isEmpty())
        assertEquals(setOf(10, 20), team)
    }

    @Test fun `пустая команда остаётся пустой`() {
        val team = mutableSetOf<Int>()
        assertTrue(keepPresent(team, setOf(10)).isEmpty())
        assertTrue(team.isEmpty())
    }
}
