package programmers_kotlin.year_2026.december

import kotlin.math.sqrt

private class Day_01_점_찍기 {
    fun solution(k: Int, d: Int): Long {
        val dd = d.toLong() * d
        var answer = 0L
        var x = 0L
        while (x <= d) {
            var maxY = sqrt((dd - x * x).toDouble()).toLong()
            while (maxY * maxY > dd - x * x) maxY--
            while ((maxY + 1) * (maxY + 1) <= dd - x * x) maxY++

            answer += maxY / k + 1
            x += k
        }
        return answer
    }
}

fun main() {
    println(Day_01_점_찍기().solution(2, 4))
}
