package programmers_kotlin.year_2026.december

private class Day_10_배열의_평균값 {
    fun solution(numbers: IntArray) = numbers.average()
}

fun main() {
    println(
        Day_10_배열의_평균값().solution(
            numbers = intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
        )
    )
}
