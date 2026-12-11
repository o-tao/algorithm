package programmers_kotlin.year_2026.december

private class Day_11_아이스_아메리카노 {
    fun solution(money: Int) = intArrayOf(money / 5500, money % 5500)
}

fun main() {
    println(
        Day_11_아이스_아메리카노().solution(
            money = 5500
        ).contentToString()
    )
}
