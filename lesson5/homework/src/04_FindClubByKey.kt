package homework5

fun <K : Any> findClubByKey(preferences: List<K>, seats: Map<K, Int>): K? =
    preferences.firstOrNull { club -> seats.getOrDefault(club, 0) > 0 }
