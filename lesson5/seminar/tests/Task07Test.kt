package seminar5

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Task07Test {
    @Test fun `неизвестного игрока не добавляет`() {
        val registry = mutableMapOf<Int, String?>(17 to null)
        assertEquals(NicknameUpdate.NOT_REGISTERED, updateNickname(registry, 42, "Маша"))
        assertEquals(mapOf(17 to null), registry)
    }

    @Test fun `первый ник назначает игроку с null`() {
        val registry = mutableMapOf<Int, String?>(17 to null, 29 to "Лев")
        assertEquals(NicknameUpdate.ASSIGNED, updateNickname(registry, 17, "Ира"))
        assertEquals(mapOf(17 to "Ира", 29 to "Лев"), registry)
    }

    @Test fun `старый ник заменяет не трогая остальных`() {
        val registry = mutableMapOf<Int, String?>(17 to null, 29 to "Лев")
        assertEquals(NicknameUpdate.REPLACED, updateNickname(registry, 29, "Leo"))
        assertEquals(mapOf(17 to null, 29 to "Leo"), registry)
    }

    @Test fun `совпавший текст считается заменой`() {
        val registry = mutableMapOf<Int, String?>(17 to "Ира")
        assertEquals(NicknameUpdate.REPLACED, updateNickname(registry, 17, "Ира"))
        assertEquals(mapOf(17 to "Ира"), registry)
    }
}
