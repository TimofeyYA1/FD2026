package homework5

fun hasConsistentSeats(
    limits: Map<String, Int>,
    assigned: Map<String, String>,
    remaining: Map<String, Int>,
): Boolean {
    if (limits.keys != remaining.keys) return false

    for (club in assigned.values) {
        if (club !in limits) return false
    }

    for ((club, limit) in limits) {
        val rem = remaining.getValue(club)
        if (rem < 0) return false

        val count = assigned.values.count { it == club }
        if (count + rem != limit) return false
    }

    return true
}
