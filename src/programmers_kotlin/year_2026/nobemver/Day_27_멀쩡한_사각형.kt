package programmers_kotlin.year_2026.nobemver

private class Day_27_멀쩡한_사각형 {
    fun solution(w: Int, h: Int): Long {
        var a = w.toLong()
        var b = h.toLong()
        while (b != 0L) {
            val t = a % b
            a = b
            b = t
        }
        return w.toLong() * h - (w + h - a)
    }
}

fun main() {
    println(Day_27_멀쩡한_사각형().solution(8, 12))
}
