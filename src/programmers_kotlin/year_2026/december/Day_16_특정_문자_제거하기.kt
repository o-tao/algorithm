package programmers_kotlin.year_2026.december

private class Day_16_특정_문자_제거하기 {
    fun solution(my_string: String, letter: String) = my_string.replace(letter, "")
}

fun main() {
    println(
        Day_16_특정_문자_제거하기().solution(
            my_string = "abcdef",
            letter = "f"
        )
    )
}
