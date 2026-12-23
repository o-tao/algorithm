package programmers_kotlin.year_2026.december

private class Day_23_최댓갓_만들기_1 {
    fun solution(numbers: IntArray): Int = numbers.sorted().let { it[it.lastIndex] * it[it.lastIndex - 1] }
}

fun main() {
    println(
        Day_23_최댓갓_만들기_1().solution(
            numbers = intArrayOf(1, 2, 3, 4, 5)
        )
    )
}
