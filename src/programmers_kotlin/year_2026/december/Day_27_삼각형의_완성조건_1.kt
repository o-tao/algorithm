package programmers_kotlin.year_2026.december

private class Day_27_삼각형의_완성조건_1 {
    fun solution(sides: IntArray): Int = if (sides.sorted()[2] < sides.sorted()[0] + sides.sorted()[1]) 1 else 2
}

fun main() {
    println(
        Day_27_삼각형의_완성조건_1().solution(
            sides = intArrayOf(1, 2, 3)
        )
    )
}
