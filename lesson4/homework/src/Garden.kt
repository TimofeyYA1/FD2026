package homework

sealed interface HarvestResult {
    data class Picked(val tomato: Tomato) : HarvestResult
    data object NotRipe : HarvestResult
}

fun tryHarvest(bush: TomatoBush): HarvestResult{
    return try{
        HarvestResult.Picked(bush.harvest())
    }catch(e: NoTomatoException){
        HarvestResult.NotRipe
    }
}

fun showHarvest(bush: TomatoBush){
    try {
        val ans = tryHarvest(bush)
        when (ans) {
            is HarvestResult.Picked -> {
                println("Собрали: ${ans.tomato.label()}")
            }
            is HarvestResult.NotRipe -> {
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
