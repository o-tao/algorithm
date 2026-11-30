package programmers_kotlin.year_2026.nobemver

private class Day_30_후보키 {
    fun solution(relation: Array<Array<String>>): Int {
        val rows = relation.size
        val cols = relation[0].size
        val answer = mutableListOf<Int>()

        val masks = (1 until (1 shl cols)).sortedBy { Integer.bitCount(it) }

        for (mask in masks) {
            if (answer.any { (it and mask) == it }) continue

            val set = relation.map { row ->
                (0 until cols).filter { (mask shr it) and 1 == 1 }
                    .joinToString(",") { row[it] }
            }.toSet()

            if (set.size == rows) answer.add(mask)
        }

        return answer.size
    }
}

fun main() {
    println(
        Day_30_후보키().solution(
            relation = arrayOf(
                arrayOf("100", "ryan", "music", "2"),
                arrayOf("200", "apeach", "math", "2"),
                arrayOf("300", "tube", "computer", "3"),
                arrayOf("400", "con", "computer", "4"),
                arrayOf("500", "muzi", "music", "3"),
                arrayOf("600", "apeach", "music", "2"),
            )
        )
    )
}
