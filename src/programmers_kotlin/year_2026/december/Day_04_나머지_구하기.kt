package programmers_kotlin.year_2026.december

private class Day_04_나머지_구하기 {
    fun solution(num1: Int, num2: Int): Int = num1 % num2
}

fun main() {
    println(
        Day_04_나머지_구하기().solution(
            num1 = 3,
            num2 = 2
        )
    )
}
