package programmers_kotlin.year_2026.december

private class Day_29_약수_구하기 {
    fun solution(n: Int): IntArray = (1..n).filter { n % it == 0 }.toIntArray()
}

fun main() {
    println(
        Day_29_약수_구하기().solution(
            n = 24
        ).contentToString()
    )
}
