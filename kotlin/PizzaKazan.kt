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