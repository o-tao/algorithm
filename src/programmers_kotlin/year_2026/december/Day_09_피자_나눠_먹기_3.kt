package programmers_kotlin.year_2026.december

import kotlin.math.ceil

private class Day_09_피자_나눠_먹기_3 {
    fun solution(slice: Int, n: Int): Int = ceil(n.toDouble() / slice).toInt()
}

fun main() {
    println(
        Day_09_피자_나눠_먹기_3().solution(
            slice = 7,
            n = 10
        )
    )
}
