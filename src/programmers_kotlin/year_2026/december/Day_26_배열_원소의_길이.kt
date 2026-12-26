package programmers_kotlin.year_2026.december

private class Day_26_배열_원소의_길이 {
    fun solution(strlist: Array<String>) = strlist.map { it.length }.toIntArray()
}

fun main() {
    println(
        Day_26_배열_원소의_길이().solution(
            strlist = arrayOf("We", "are", "the", "world!")
        ).contentToString()
    )
}
