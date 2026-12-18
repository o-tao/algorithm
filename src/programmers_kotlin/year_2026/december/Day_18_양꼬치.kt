package programmers_kotlin.year_2026.december

private class Day_18_양꼬치 {
    fun solution(n: Int, k: Int) = (n * 12000) + ((k - (n / 10)) * 2000)
}

fun main() {
    println(
        Day_18_양꼬치().solution(
            n = 10,
            k = 3
        )
    )
}
