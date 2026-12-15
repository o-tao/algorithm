package programmers_kotlin.year_2026.december

private class Day_15_문자_반복_출력하기 {
    fun solution(my_string: String, n: Int): String {
        var answer = ""
        for (char in my_string) {
            answer += char.toString().repeat(n)
        }
        return answer
    }
}

fun main() {
    println(
        Day_15_문자_반복_출력하기().solution(
            my_string = "hello",
            n = 3
        )
    )
}
