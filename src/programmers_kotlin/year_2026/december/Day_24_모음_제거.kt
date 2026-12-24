package programmers_kotlin.year_2026.december

private class Day_24_모음_제거 {
    fun solution(my_string: String): String = my_string.filter { it !in setOf('a', 'e', 'i', 'o', 'u') }
}

fun main() {
    println(
        Day_24_모음_제거().solution(
            my_string = "bus"
        )
    )
}
