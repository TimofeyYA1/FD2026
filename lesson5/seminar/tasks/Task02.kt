package seminar5

/**
 * 2. Кто вышел на старт?
 *
 * В team хранятся ID участников команды, в checkedIn — ID тех, кто отметился
 * на входе. Измени тот же объект team: оставь только участников команды,
 * которые отметились. Верни множество ID тех, кого вычеркнул.
 * Не добавляй участников из других команд и не меняй checkedIn.
 * Если никого не вычеркнул, верни пустое множество. Порядок не важен.
 *
 * Пример: team = {10, 20, 30}, checkedIn = {20, 30, 40}.
 * В team останется {20, 30}, ответ — {10}.
 */
fun keepPresent(team: MutableSet<Int>, checkedIn: Set<Int>): Set<Int> {
    var a = MutableSetOf<Int>()
    for (i in checkedIn) {
        var x=team[i]
        a.add()
        team.remove(i)
    }
    return a
}
