class Solution {
fun tribonacci(n: Int): Int {
    if (n ==0 ) return 0
    if (n < 3) return 1
    var i0 = 0
    var i1 = 1
    var i2 = 1
    var sum = 0
    (3..n).forEach { _ ->
        sum = i0 + i1 + i2
        i0 = i1
        i1 = i2
        i2 = sum
    }
    return sum
}

}
