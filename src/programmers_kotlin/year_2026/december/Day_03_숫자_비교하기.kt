package programmers_kotlin.year_2026.december

class Day_03_숫자_비교하기 {
    fun solution(num1: Int, num2: Int) = if (num1 == num2) 1 else -1
}

fun main() {
    println(
        Day_03_숫자_비교하기().solution(
            num1 = 2,
            num2 = 3
        )
    )
}
