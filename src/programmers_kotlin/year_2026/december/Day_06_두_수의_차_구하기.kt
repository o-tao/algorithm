package programmers_kotlin.year_2026.december

private class Day_06_두_수의_차_구하기 {
    fun solution(num1: Int, num2: Int): Int = num1 - num2
}

fun main() {
    println(
        Day_06_두_수의_차_구하기().solution(
            num1 = 2,
            num2 = 3
        )
    )
}
