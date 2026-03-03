package mobileoperator

class PremiumMobileOperator(
    name: String,
    costPerMinute: Double,
    coverageArea: Double,
    val hasConnectionFee: Boolean
) : BaseMobileOperator(name, costPerMinute, coverageArea) {
    constructor(operator: PremiumMobileOperator) : this(
        operator.name,
        operator.costPerMinute,
        operator.coverageArea,
        operator.hasConnectionFee
    )
    override fun calculateQuality(): Double {
        val baseQuality = super.calculateQuality()
        return if (hasConnectionFee) {
            0.7 * baseQuality
        } else {
            1.5 * baseQuality
        }
    }
    override fun printInfo() {
        println("Информация об операторе:\n" +
                "Название: $name\n" +
                "Стоимость 1 минуты: ${"%.2f".format(costPerMinute)} руб.\n" +
                "Площадь покрытия: ${"%.2f".format(coverageArea)} км²\n" +
                "Качество (Q): ${"%.2f".format(calculateQuality())}")
    }
}