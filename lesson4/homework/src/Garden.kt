package homework

sealed class HarvestResult {
    data class Picked(val tomato: Tomato) : HarvestResult()
    object NotRipe : HarvestResult()
}

fun tryHarvest(bush: TomatoBush): HarvestResult =
    try {
        HarvestResult.Picked(bush.harvest())
    } catch (_: NoTomatoException) {
        HarvestResult.NotRipe
    }

fun showHarvest(bush: TomatoBush) {
    try {
        when (val result = tryHarvest(bush)) {
            is HarvestResult.Picked -> println("Собрали: ${result.tomato.label()}")
            HarvestResult.NotRipe -> println("Собирать пока рано")
        }
    } finally {
        println("Осмотр завершён")
    }
}

fun main() {
    val bush = TomatoBush("Черри")
    val can = WateringCan()

    bush.water(can)
    bush.water(can)
    showHarvest(bush) // Собирать пока рано

    bush.water(can) // третий полив — плод созрел
    showHarvest(bush) // Собрали: Черри
}


