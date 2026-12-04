package homework5

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class EnrollmentTest {
    @Test
    fun `следующий ученик учитывает уже занятое место`() {
        val requests = listOf(
            Application("Ира", listOf("Роботы")),
            Application("Лев", listOf("Роботы", "Медиа")),
            Application("Ян", listOf("Медиа")),
        )
        val result = enroll(requests, mapOf("Роботы" to 1, "Медиа" to 1, "Шахматы" to 2))
        assertEquals(mapOf("Ира" to "Роботы", "Лев" to "Медиа"), result.assigned)
        assertEquals(listOf("Ян"), result.waiting)
        assertEquals(mapOf("Роботы" to 0, "Медиа" to 0, "Шахматы" to 2), result.remaining)
    }

    @Test
    fun `сохраняет порядок ожидания и не расходует место на отказ`() {
        val requests = listOf(
            Application("Ян", listOf("Театр")),
            Application("Ира", listOf("Медиа")),
            Application("Аня", emptyList()),
            Application("Лев", listOf("Медиа")),
        )
        val result = enroll(requests, mapOf("Медиа" to 1))
        assertEquals(mapOf("Ира" to "Медиа"), result.assigned)
        assertEquals(listOf("Ян", "Аня", "Лев"), result.waiting)
        assertEquals(mapOf("Медиа" to 0), result.remaining)
    }

    @Test
    fun `лимит больше одного расходуется по одному месту`() {
        val requests = listOf("Ира", "Лев", "Ян").map { Application(it, listOf("Медиа")) }
        val result = enroll(requests, mapOf("Медиа" to 2))
        assertEquals(mapOf("Ира" to "Медиа", "Лев" to "Медиа"), result.assigned)
        assertEquals(listOf("Ян"), result.waiting)
        assertEquals(mapOf("Медиа" to 0), result.remaining)
    }

    @Test
    fun `исходные лимиты не меняются и повторный запуск даёт тот же результат`() {
        val limits = mutableMapOf("Медиа" to 1)
        val preferences = mutableListOf("Театр", "Медиа")
        val requests = mutableListOf(Application("Ира", preferences))
        val result = enroll(requests, limits)
        assertEquals(mapOf("Ира" to "Медиа"), result.assigned)
        assertEquals(mapOf("Медиа" to 1), limits)
        assertEquals(listOf(Application("Ира", listOf("Театр", "Медиа"))), requests)
        assertEquals(listOf("Театр", "Медиа"), preferences)
        assertEquals(result, enroll(requests, limits))
    }

    @Test
    fun `без заявок все места свободны в исходном количестве`() {
        val limits = mapOf("Медиа" to 0, "Роботы" to 2)
        assertEquals(Enrollment(emptyMap(), emptyList(), limits), enroll(emptyList(), limits))
    }

    @Test
    fun `без кружков все остаются в ожидании`() {
        val result = enroll(listOf(Application("Ира", listOf("Медиа"))), emptyMap())
        assertEquals(Enrollment(emptyMap(), listOf("Ира"), emptyMap()), result)
    }
}
