fun calculatePowerOutput(capacity: Double, efficiency: Double, sunlightHours: Double): Double {
    // Розрахунок виробленої енергії (кВт·год) = Потужність (кВт) * ККД * Години сонячного світла
    return capacity * efficiency * sunlightHours
}

fun calculateProfit(powerOutput: Double, pricePerKWh: Double, maintenanceCost: Double): Double {
    // Прибуток = (Вироблена енергія * Ціна за кВт·год) - Витрати на обслуговування
    return (powerOutput * pricePerKWh) - maintenanceCost
}

fun forecastSunlightHours(baseHours: Double, weatherFactor: Double): Double {
    // Прогноз годин сонячного світла з урахуванням погодних умов (weatherFactor від 0 до 1)
    return baseHours * weatherFactor
}

fun main() {
    val capacity = 500.0 // Потужність СЕС, кВт (гіпотетично для варіанту 3)
    val efficiency = 0.85 // ККД системи (85%)
    val baseSunlightHours = 5.0 // Середня кількість сонячних годин на день
    val weatherFactor = 0.9 // Фактор погоди (90% від норми, наприклад, хмарність)
    val pricePerKWh = 0.12 // Ціна за 1 кВт·год, євро (гіпотетично)
    val maintenanceCost = 50.0 // Щоденні витрати на обслуговування, євро

    // Розрахунки
    val forecastedHours = forecastSunlightHours(baseSunlightHours, weatherFactor)
    val powerOutput = calculatePowerOutput(capacity, efficiency, forecastedHours)
    val profit = calculateProfit(powerOutput, pricePerKWh, maintenanceCost)

    // Виведення результатів
    println("Results for Solar Power Plant (Variant 3):")
    println("Forecasted sunlight hours: %.2f hours".format(forecastedHours))
    println("Power output: %.2f kWh".format(powerOutput))
    println("Daily profit: %.2f EUR".format(profit))
}