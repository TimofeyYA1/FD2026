package homework

import homework.HarvestResult.*

sealed interface HarvestResult {
    data class Picked(val tomato: Tomato) : HarvestResult
    data object NotRipe : HarvestResult
}

fun tryHarvest(bush: TomatoBush): HarvestResult = try {
    Picked(bush.harvest())
} catch (ex: NoTomatoException) {
    NotRipe
}

fun showHarvest(bush: TomatoBush) {
    try {
        when (val result = tryHarvest(bush)) {
            is Picked -> println("Собрали: ${result.tomato.label()}")
            NotRipe -> println("Собирать пока рано")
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