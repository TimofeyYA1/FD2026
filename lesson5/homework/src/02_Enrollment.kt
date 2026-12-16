package homework5

data class Application(val student: String, val preferences: List<String>)

data class Enrollment(
    val assigned: Map<String, String>,
    val waiting: List<String>,
    val remaining: Map<String, Int>,
)

/**z
 * 2. Распредели места.
 *
 * Обрабатывай applications в исходном порядке. Идентификаторы учеников
 * уникальны: на каждого ученика приходит ровно одна заявка. limits содержит
 * неотрицательные лимиты мест по кружкам.
 *
 * Для каждой заявки используй findClub с текущими остатками мест. Если выбрал
 * кружок, добавь пару «ученик -> кружок» в assigned и уменьши остаток на одно
 * место. Иначе добавь ученика в конец waiting. Для следующей заявки используй
 * уже обновлённые остатки. В remaining должны остаться все исходные кружки,
 * включая те, где мест стало ноль. Порядок ключей карт не важен.
 * Не меняй ни одну из входных коллекций.
 *
 * Пример: в «Роботах» и «Медиа» по одному месту. Ира хочет в «Роботы»,
 * Лев — сначала в «Роботы», затем в «Медиа», Ян — только в «Медиа».
 * Ира попадает в «Роботы», Лев в «Медиа», Ян остаётся в waiting.
 * Остаток по обоим кружкам — 0. Для пустого списка заявок лимиты не меняются.
 *
 * Подсказка: сделай рабочую копию лимитов через toMutableMap(). После выбора
 * кружка он точно есть в карте остатков, поэтому можно использовать getValue.
 */
fun enroll(applications: List<Application>, limits: Map<String, Int>): Enrollment {
    val remaining = limits.toMutableMap()
    val assigned = mutableMapOf<String, String>()
    val waiting = mutableListOf<String>()
    for (aplication in applications) {
        val club = findClub(aplication.preferences, remaining)
        if (club == null) {
            waiting.add(aplication.student)
        } else {
            assigned[aplication.student] = club
            remaining[club] = remaining.getValue(club) - 1
        }
    }
    return Enrollment(
        assigned = assigned,
        waiting = waiting,
        remaining = remaining,
    )
}
