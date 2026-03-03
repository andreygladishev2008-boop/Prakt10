package mobileoperator

class OperatorAnalyzer {
    fun analyzeOperators(operators: List<QualityCalculable>) {
        println("\nАнализ операторов")
        operators.forEachIndexed { index, operator ->
            println("\nОператор ${index + 1}:")
            println("Качество: ${operator.getQualityDescription()}")
            println("Значение качества: ${"%.2f".format(operator.calculateQuality())}")
        }
        val bestOperator = operators.maxByOrNull { it.calculateQuality() }
        bestOperator?.let {
            println("\nЛучший оператор: ${it.getQualityDescription()}")
        }
    }
}