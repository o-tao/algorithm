package programmers_kotlin.year_2026.december

private class Day_20_배열_자르기 {
    fun solution(numbers: IntArray, num1: Int, num2: Int) = numbers.sliceArray(num1..num2)
}

fun main() {
    println(
        Day_20_배열_자르기().solution(
            numbers = intArrayOf(1, 2, 3, 4, 5),
            num1 = 1,
            num2 = 3
        ).contentToString()
    )
}
