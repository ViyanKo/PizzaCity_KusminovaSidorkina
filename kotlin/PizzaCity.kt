abstract class PizzaCity (
    val neapolitanPizzaPrice: Double, val romanPizzaPrice: Double,
    val sicilianPizzaPrice: Double, val tyroleanPizzaPrice: Double
) {
    var neapolitanPizzaCount = 0
    var romanPizzaCount = 0
    var sicilianPizzaCount = 0
    var tyroleanPizzaCount = 0

    var pizzaCoffee1 = 0
    var pizzaCoffee2 = 0
    var pizzaCoffee3 = 0
    var pizzaCoffee4 = 0

    var checkCount = 0.0
    var noCheckCount = 0.0
    var coffeeCount = 0.0
    var noCoffeeCount = 0.0

    var sauce1Count = 0
    var sauce2Count = 0
    var noSauceCount = 0

    abstract fun neapolitanPizzaSale ()
    abstract fun romanPizzaSale ()
    abstract fun sicilianPizzaSale ()
    abstract fun tyroleanPizzaSale ()

    fun showStatistic(currentPizzaCity: PizzaCity) {
        println("Продано неополитанской пиццы: $neapolitanPizzaCount")
        println("Продано римской пиццы: $romanPizzaCount")
        println("Продано сицилийской пиццы: $sicilianPizzaCount")
        println("Продано тирольской пиццы: $tyroleanPizzaCount")

        val money = neapolitanPizzaCount * neapolitanPizzaPrice +
                romanPizzaCount * romanPizzaPrice +
                sicilianPizzaCount * sicilianPizzaPrice +
                tyroleanPizzaCount * tyroleanPizzaPrice
        println("Общая сумма выручки за пиццы: $money")
        println()

        if ((currentPizzaCity is PizzaKazan) || (currentPizzaCity is PizzaPeter)) {
            println("Продано кофе: $coffeeCount\nОбщая сумма выручки за кофе: ${coffeeCount * 200}")


            println("${(coffeeCount / (coffeeCount + noCoffeeCount)) * 100}% - человек покупают кофе, ${(noCoffeeCount / (coffeeCount + noCoffeeCount)) * 100}% - не покупают кофе.")
            if (coffeeCount != 0.0) {
                println()
                val popularWithCoffee = popularPizzaCoffee()
                println("Чаще всего кофе покупают к: $popularWithCoffee")
                printCoffeeStatistic("Неополитанская пицца", neapolitanPizzaCount, pizzaCoffee1)
                printCoffeeStatistic("Римская пицца", romanPizzaCount, pizzaCoffee2)
                printCoffeeStatistic("Сицилийская пицца", sicilianPizzaCount, pizzaCoffee3)
                printCoffeeStatistic("Тирольская пицца", tyroleanPizzaCount, pizzaCoffee4)
                println()
            }
        }

        if (currentPizzaCity is PizzaKazan) {
            println()
            val totalSauces = sauce1Count + sauce2Count + noSauceCount
            if (totalSauces > 0) {
                println("Статистика по соусам:")
                println("Сырный соус: $sauce1Count ")
                println("Соус тартар: $sauce2Count ")
                println("Без соуса: $noSauceCount ")
                println("Выручка за соусы: ${(sauce1Count + sauce2Count) * 50.0}")
                println()
            }
        }

        if ((currentPizzaCity is PizzaKazan) || (currentPizzaCity is PizzaMoscow)) {
            println("Всего показано чеков: $checkCount\nОбщая сумма скидок: ${checkCount * 50}")
            println("${(checkCount / (checkCount + noCheckCount)) * 100}% - человек показывают чек, ${(noCheckCount / (checkCount + noCheckCount)) * 100}% - не показывают чек.")
            println()
        }

        val allmoney = money + (coffeeCount * 200) - (checkCount * 50)
        println("Всего заработано: $allmoney")
        println()
        println()
    }
    fun printCoffeeStatistic(pizzaName: String, totalPizzaCount: Int, pizzaCoffeeCount: Int) {
        val percentage = if (totalPizzaCount > 0) (pizzaCoffeeCount.toDouble() / totalPizzaCount) * 100 else 0.0
        println("$pizzaName: $pizzaCoffeeCount/$totalPizzaCount (${percentage}%)")
    }
    fun popularPizzaCoffee(): String {
        val percentages = listOf(
            "Неополитанская пицца" to if (neapolitanPizzaCount > 0) pizzaCoffee1.toDouble() / neapolitanPizzaCount else 0.0,
            "Римская пицца" to if (romanPizzaCount > 0) pizzaCoffee2.toDouble() / romanPizzaCount else 0.0,
            "Сицилийская пицца" to if (sicilianPizzaCount > 0) pizzaCoffee3.toDouble() / sicilianPizzaCount else 0.0,
            "Тирольская пицца" to if (tyroleanPizzaCount > 0) pizzaCoffee4.toDouble() / tyroleanPizzaCount else 0.0
        )

        val maxPercentage = percentages.maxByOrNull { it.second }?.second ?: 0.0
        val mostPopular = percentages.filter { it.second == maxPercentage }.map { it.first }

        return if (mostPopular.size == 1) mostPopular[0] else mostPopular.joinToString(", ")
    }
    fun recordCoffeePurchase(pizzaType: String) {
        when (pizzaType) {
            "neapolitan" -> pizzaCoffee1++
            "roman" -> pizzaCoffee2++
            "sicilian" -> pizzaCoffee3++
            "tyrolean" -> pizzaCoffee4++
        }
    }
}