package mobileoperator

open class BaseMobileOperator(
    override val name: String,
    override val costPerMinute: Double,
    override val coverageArea: Double
) : MobileOperator(name, costPerMinute, coverageArea), QualityCalculable {
    constructor(operator: BaseMobileOperator) : this(
        operator.name,
        operator.costPerMinute,
        operator.coverageArea
    )
    constructor() : this("Неизвестный оператор", 0.0, 0.0)
    override fun calculateQuality(): Double {
        return if (costPerMinute > 0) {
            100 * coverageArea / costPerMinute
        } else {
            0.0
        }
    }
    override fun printInfo() {
        println("Информация об операторе:")
        println("Название: $name")
        println("Стоимость 1 минуты: ${"%.2f".format(costPerMinute)} руб.")
        println("Площадь покрытия: ${"%.2f".format(coverageArea)} км²")
        println("Качество (Q): ${"%.2f".format(calculateQuality())}")
    }
    override fun getQualityDescription(): String {
        val quality = calculateQuality()
        return when {
            quality > 1000 -> "Отличное качество связи"
            quality > 500 -> "Хорошее качество связи"
            quality > 100 -> "Среднее качество связи"
            quality > 0 -> "Низкое качество связи"
            else -> "Качество не определено"
        }
    }
}