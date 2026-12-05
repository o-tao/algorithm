package programmers_kotlin.year_2026.december

private class Day_05_나이_출력 {
    fun solution(age: Int): Int = 2022 - age + 1
}

fun main() {
    println(
        Day_05_나이_출력().solution(
            age = 40
        )
    )
}
