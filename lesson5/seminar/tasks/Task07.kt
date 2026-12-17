package seminar5

enum class NicknameUpdate { NOT_REGISTERED, ASSIGNED, REPLACED }

/**
 * 7. Можно ли обновить ник?
 *
 * В registry ключ — ID зарегистрированного игрока. Значение null означает,
 * что игрок есть, но ник пока не назначен. Новый ник уже проверен.
 * - ID отсутствует: верни NOT_REGISTERED и не добавляй запись.
 * - ID есть, ник null: запиши новый ник и верни ASSIGNED.
 * - ID есть, ник задан: запиши новый ник и верни REPLACED,
 *   даже если текст совпадает со старым.
 * Меняй тот же объект registry, не трогай записи других игроков.
 *
 * Пример: {17=null, 29="Лев"}. Обновить ник 17 на "Ира" → ASSIGNED,
 * обновить ник 29 на "Leo" → REPLACED, обновить ник 42 → NOT_REGISTERED.
 */
fun updateNickname(registry: MutableMap<Int, String?>, id: Int, nickname: String): NicknameUpdate{
    if (id !in registry) {
        return NicknameUpdate.NOT_REGISTERED
    } else if (id in registry && registry[id] == null) {
        registry[id] = nickname
        return NicknameUpdate.ASSIGNED
    } else {
        registry[id] = nickname
        return NicknameUpdate.REPLACED
    }
}
