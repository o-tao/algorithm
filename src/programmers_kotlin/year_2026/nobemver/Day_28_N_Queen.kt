package programmers_kotlin.year_2026.nobemver

private class Day_28_N_Queen {
    fun solution(n: Int): Int {
        val col = BooleanArray(n)
        val diag1 = BooleanArray(2 * n)
        val diag2 = BooleanArray(2 * n)
        var answer = 0

        fun place(row: Int) {
            if (row == n) {
                answer++
                return
            }
            for (c in 0 until n) {
                if (col[c] || diag1[row + c] || diag2[row - c + n]) continue
                col[c] = true; diag1[row + c] = true; diag2[row - c + n] = true
                place(row + 1)
                col[c] = false; diag1[row + c] = false; diag2[row - c + n] = false
            }
        }

        place(0)
        return answer
    }
}

fun main() {
    println(Day_28_N_Queen().solution(4))
}
