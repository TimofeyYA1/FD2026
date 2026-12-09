package homework

sealed interface HarvestResult {
    data class Picked(val tomato: Tomato) : HarvestResult
    data object NotRipe : HarvestResult
}
//
//Файл: [`Garden.kt`](src/Garden.kt). Тип `HarvestResult` уже дан.
// В `tryHarvest()` вызови `harvest()`: при успехе верни `Picked` с плодом, а на `NoTomatoException` верни `NotRipe`. Сделай `try/catch` выражением и не перехватывай другие исключения.
//
//**Проверка в IDEA:** открой [`GardenTest.kt`](test/GardenTest.kt) и нажми зелёную стрелку слева от `HarvestResultTest`.
fun tryHarvest(bush: TomatoBush): HarvestResult {
    try {
        val t = bush.harvest()
        return HarvestResult.Picked(t)
    } catch (e : NoTomatoException) {
        return HarvestResult.NotRipe
    }

}
//
//В `showHarvest()` вызови `tryHarvest()` и разбери результат через `when` **без `else`**.
// Для `Picked` напечатай `Собрали: <подпись помидора>`, для `NotRipe` напечатай `Собирать пока рано`. В `finally` напечатай `Осмотр завершён`. Не возвращай ничего из `finally`.
//
//**Проверка в IDEA:** в [`GardenTest.kt`](test/GardenTest.kt) запусти `GardenScenarioTest`. Чтобы посмотреть весь сценарий, открой [`Garden.kt`](src/Garden.kt) и нажми зелёную стрелку слева от `main()`.
fun showHarvest(bush: TomatoBush): Unit {
    when(val r = tryHarvest(bush)) {
        is HarvestResult.Picked -> println("Собрали: ${r.tomato.label()}")
        HarvestResult.NotRipe -> println("Собирать пока рано")
    }
    println("Осмотр завершён")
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