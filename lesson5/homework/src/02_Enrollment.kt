package homework5

fun enroll(applications: List<Application>, limits: Map<String, Int>): Enrollment {
    val assigned = mutableMapOf<String, String>()
    val waiting = mutableListOf<String>()
    val remaining = limits.toMutableMap()

    for (app in applications) {
        val club = findClub(app.preferences, remaining)
        if (club != null) {
            assigned[app.student] = club
            remaining[club] = remaining.getValue(club) - 1
        } else {
            waiting.add(app.student)
        }
    }

    return Enrollment(assigned, waiting, remaining)
}
