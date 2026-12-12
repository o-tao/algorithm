package programmers_kotlin.year_2026.december

private class Day_12_배열_뒤집기 {
    fun solution(num_list: IntArray) = num_list.reversed()
}

fun main() {
    println(
        Day_12_배열_뒤집기().solution(
            num_list = intArrayOf(1, 2, 3, 4, 5)
        )
    )
}
