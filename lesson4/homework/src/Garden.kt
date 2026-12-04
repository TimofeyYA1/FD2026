package homework

sealed interface HarvestResult {
    data class Picked(val tomato: Tomato) : HarvestResult
    data object NotRipe : HarvestResult
}

fun tryHarvest(bush: TomatoBush): HarvestResult = try {
    val tomato = bush.harvest()
    HarvestResult.Picked(tomato)
} catch (e: NoTomatoException) {
    HarvestResult.NotRipe
}


fun showHarvest(bush: TomatoBush) {
    try {
        val harvest = tryHarvest(bush)
        when (harvest) {
            is HarvestResult.Picked -> println("Собрали: ${harvest.tomato.label()}")

            HarvestResult.NotRipe -> {
                println("Собирать пока рано")
            }
        }
    } finally {
        println("Осмотр завершён")
    }
    }
fun main() {
    val bush = TomatoBush("  Черри  ")
    val can = WateringCan()
    repeat(2) { bush.water(can) }
    println(bush.peek()?.label() ?: "Плода пока нет")
    showHarvest(bush)
    try {
        bush.water(can)
    } catch (e: EmptyWateringCanException) {
        println("Лейка пуста, доливаем воду")
        can.refill()
        bush.water(can)
    }
    showHarvest(bush)
    check(bush.peek() == null)
}
