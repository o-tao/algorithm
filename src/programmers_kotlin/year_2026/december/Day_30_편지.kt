package programmers_kotlin.year_2026.december

private class Day_30_편지 {
    fun solution(message: String): Int = message.length * 2
}

fun main() {
    println(
        Day_30_편지().solution(
            message = "happy birthday!"
        )
    )
}
