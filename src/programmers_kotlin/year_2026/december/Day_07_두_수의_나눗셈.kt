package programmers_kotlin.year_2026.december

private class Day_07_두_수의_나눗셈 {
    fun solution(num1: Int, num2: Int): Int = ((num1 / num2) * 1000)
}

fun main() {
    println(
        Day_07_두_수의_나눗셈().solution(
            num1 = 3,
            num2 = 2
        )
    )
}
