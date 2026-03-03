package mobileoperator
abstract class MobileOperator (
    open val name: String,
    open val costPerMinute: Double,
    open val coverageArea: Double) {
    abstract fun calculateQuality(): Double
    abstract fun printInfo()
}
interface QualityCalculable
{
    fun calculateQuality(): Double
    fun getQualityDescription(): String
}