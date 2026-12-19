package programmers_kotlin.year_2026.december

private class Day_19_짝수의_합 {
    fun solution(n: Int) = (0..n).filter { it % 2 == 0 }.sum()
}

fun main() {
    println(
        Day_19_짝수의_합().solution(
            n = 10
        )
    )
}
