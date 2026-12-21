package programmers_kotlin.year_2026.december

import kotlin.math.sqrt

private class Day_21_순서쌍의_개수 {
    fun solution(n: Int) = (1..sqrt(n.toDouble()).toInt()).filter { n % it == 0 }.sumOf { if (it * it == n) 1.toInt() else 2 }
}

fun main() {
    println(
        Day_21_순서쌍의_개수().solution(
            n = 20
        )
    )
}
