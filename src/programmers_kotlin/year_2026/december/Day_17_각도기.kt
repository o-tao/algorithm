package programmers_kotlin.year_2026.december

private class Day_17_각도기 {
    fun solution(angle: Int): Int {
        return when (angle) {
            in 1..89 -> 1
            90 -> 2
            in 91..179 -> 3
            180 -> 4
            else -> 0
        }
    }
}

fun main() {
    println(
        Day_17_각도기().solution(
            angle = 70
        )
    )
}
