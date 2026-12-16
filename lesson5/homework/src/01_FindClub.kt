package homework5

fun findClub(preferences: List<String>, seats: Map<String, Int>): String? {
    return preferences.firstOrNull { club ->
        seats.getOrDefault(club, 0) > 0
    }
}
