package programmers_kotlin.year_2026.december

private class Day_28_대문자와_소문자 {
    fun solution(my_string: String): String =
        my_string.map {
            when {
                it.isLowerCase() -> it.uppercaseChar()
                else -> it.lowercaseChar()
            }
        }.joinToString("")
}

fun main() {
    println(
        Day_28_대문자와_소문자().solution(
            my_string = "cccCCC"
        )
    )
}
