package mobileoperator

fun main() {
    println("Демонстрация работы с операторами мобильной связи\n")
    val operators = listOf(
        BaseMobileOperator("МТС", 2.5, 15000.0),
        BaseMobileOperator("Билайн", 2.0, 12000.0),
        BaseMobileOperator("Мегафон", 2.3, 18000.0)
    )
    println("Операторы базового класса")
    operators.forEachIndexed { index, operator ->
        println("\nОператор ${index + 1}:")
        operator.printInfo()
    }
    val premiumOperators = listOf(
        PremiumMobileOperator("МТС Премиум", 3.5, 20000.0, true),
        PremiumMobileOperator("Билайн Премиум", 3.0, 18000.0, false),
        PremiumMobileOperator("Мегафон Премиум", 4.0, 22000.0, true)
    )
    println("\nПремиум операторы")
    premiumOperators.forEachIndexed { index, operator ->
        println("\nПремиум оператор ${index + 1}:")
        operator.printInfo()
    }
    val analyzer = OperatorAnalyzer()
    analyzer.analyzeOperators(operators + premiumOperators)
}