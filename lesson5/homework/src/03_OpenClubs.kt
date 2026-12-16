package homework5

fun openClubs(remaining: Map<String, Int>): Map<String, Int> {
    return remaining.filterValues { seats ->
        seats > 0
    }
}
