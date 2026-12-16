package homework5

fun hasConsistentSeats(
    limits: Map<String, Int>,
    assigned: Map<String, String>,
    remaining: Map<String, Int>,
): Boolean {
    if (limits.keys != remaining.keys) return false
    if (assigned.values.any { club -> club !in limits }) return false

    val assignedCounts = assigned.values.groupingBy { it }.eachCount()

    return limits.all { (club, limit) ->
        val rem = remaining.getValue(club)
        val count = assignedCounts.getOrDefault(club, 0)
        rem >= 0 && count + rem == limit
    }
}
