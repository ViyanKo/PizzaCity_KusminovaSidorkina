import kotlin.system.exitProcess

abstract class PizzaCity(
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

        if ((currentPizzaCity is PizzaKazan)||(currentPizzaCity is PizzaPeter)) {
            println("Продано кофе: $coffeeCount\nОбщая сумма выручки за кофе: ${coffeeCount * 200}")


            println("${(coffeeCount / (coffeeCount + noCoffeeCount)) * 100}% - человек покупают кофе, ${(noCoffeeCount / (coffeeCount + noCoffeeCount)) * 100}% - не покупают кофе.")
            if(coffeeCount!=0.0) {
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

        if ((currentPizzaCity is PizzaKazan)||(currentPizzaCity is PizzaMoscow)) {
            println("Всего показано чеков: $checkCount\nОбщая сумма скидок: ${checkCount * 50}")
            println("${(checkCount / (checkCount + noCheckCount)) * 100}% - человек показывают чек, ${(noCheckCount / (checkCount + noCheckCount)) * 100}% - не показывают чек.")
            println()
        }

        val allmoney = money + (coffeeCount*200) - (checkCount*50)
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

class PizzaPeter (
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), Drink {
    var currentPizzaType = ""
    override fun drinkSale() {
        println("Вы будете кофе?")
        println("1.Да\n2.Нет")
        if(readln() == "1") {
            println("С Ваc 200 рублей")
            coffeeCount++
            recordCoffeePurchase(currentPizzaType)
        }
        else {noCoffeeCount++}
        currentPizzaType = ""
    }


    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        currentPizzaType = "neapolitan"
        println("Спасибо за покупку неополитанской пиццы в Санкт-Петербурге!")
    }
    override fun romanPizzaSale() {
        romanPizzaCount++
        currentPizzaType = "roman"
        println("Спасибо за покупку римской пиццы в Санкт-Петербурге!")
    }
    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Санкт-Петербурге!")
    }
    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        currentPizzaType = "sicilian"
        println("Спасибо за покупку тирольской пиццы в Санкт-Петербурге!")
    }
}

class PizzaMoscow (
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), CheckPhoto {
    override fun showCheckPhoto() {

        println("У Вас есть фотография чека?")
        println("1.Да\n2.Нет")
        if (readln() == "1") {
            println("Вам будет скидка в 50 рублей с покупки")
            checkCount++
        }
        else noCheckCount++
    }
    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неополитанской пиццы в Москве!")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Москве!")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Москве!")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Москве!")
    }
}

class PizzaKazan (
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), CheckPhoto, Drink, Sause {

    var currentPizzaType = ""

    override fun showCheckPhoto() {
        println("У Вас есть фотография чека?")
        println("1.Да\n2.Нет")
        if (readln() == "1") {
            println("Вам будет скидка в 50 рублей с покупки")
            checkCount++
        } else {
            noCheckCount++
        }
    }

    override fun drinkSale() {
        println("Вы будете кофе?")
        println("1.Да\n2.Нет")
        if (readln() == "1") {
            println("С Ваc 200 рублей")
            coffeeCount++
            recordCoffeePurchase(currentPizzaType)
        } else {
            noCoffeeCount++
        }
    }

    override fun sauseChoice() {
        println("Хотите добавить соус к пицце?")
        println("1. Сырный соус - 50 рублей")
        println("2. Соус тартар - 50 рублей")
        println("3. Без соуса")
        when (readln()) {
            "1" -> {
                println("Добавлен сырный соус. С Вас 50 рублей.")
                sauce1Count++
            }

            "2" -> {
                println("Добавлен соус тартар. С Вас 50 рублей.")
                sauce2Count++
            }

            "3" -> {
                println("Пицца без соуса.")
                noSauceCount++
            }

            else -> {
                println("Неверный выбор, соус не добавлен.")
                noSauceCount++
            }
        }
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        currentPizzaType = "neapolitan"
        println("Спасибо за покупку неополитанской пиццы в Санкт-Петербурге!")
    }
    override fun romanPizzaSale() {
        romanPizzaCount++
        currentPizzaType = "roman"
        println("Спасибо за покупку римской пиццы в Санкт-Петербурге!")
    }
    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Санкт-Петербурге!")
    }
    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        currentPizzaType = "sicilian"
        println("Спасибо за покупку тирольской пиццы в Санкт-Петербурге!")
    }
}



fun main() {

    val pizzaPeter = PizzaPeter(
        175.0, 241.5,
        167.5, 215.0
    )
    val pizzaMoscow = PizzaMoscow(
        215.0, 250.5,
        180.5, 240.0
    )
    val pizzaKazan = PizzaKazan(
        180.0, 210.5,
        192.0, 230.5
    )
    var currentPizzaCity: PizzaCity

    while(true) {
        println("Добрый день! Выберите город")
        println("1. Москва\n2. Санкт-Петербург\n3. Казань\n0. Выход из программы")

        currentPizzaCity = when(readln())
        {
            "1" -> pizzaMoscow
            "2" -> pizzaPeter
            "3" -> pizzaKazan
            "0" -> break
            else -> {
                println("ERROR")
                continue
            }
        }
        println("Выберите пиццу:")
        println("1. Неополитанская пицца\n2. Римская пицца\n3. Сицилийская пицца\n4. Тирольская пицца\n0. Показать статистику")
        selectPizza(currentPizzaCity)
    }
}

fun selectPizza(currentPizzaCity: PizzaCity) {
    when (readln()) {
        "1" -> {
            currentPizzaCity.neapolitanPizzaSale()
            selectAddService(currentPizzaCity)
        }

        "2" -> {
            currentPizzaCity.romanPizzaSale()
            selectAddService(currentPizzaCity)
        }

        "3" -> {
            currentPizzaCity.sicilianPizzaSale()
            selectAddService(currentPizzaCity)
        }

        "4" -> {
            currentPizzaCity.tyroleanPizzaSale()
            selectAddService(currentPizzaCity)
        }

        "0" -> currentPizzaCity.showStatistic(currentPizzaCity)
        else -> {
            println("ERROR")
            exitProcess(1)
        }
    }
}

fun selectAddService(currentPizzaCity: PizzaCity) {
    when(currentPizzaCity) {
        is PizzaKazan -> {
            (currentPizzaCity as CheckPhoto).showCheckPhoto()
            (currentPizzaCity as Drink).drinkSale()
            (currentPizzaCity as Sause).sauseChoice()
        }
        is CheckPhoto -> currentPizzaCity.showCheckPhoto()
        is Drink -> currentPizzaCity.drinkSale()

    }
}

interface CheckPhoto {
    fun showCheckPhoto()
}
interface Drink {
    fun drinkSale()
}
interface Sause {
    fun sauseChoice()
}