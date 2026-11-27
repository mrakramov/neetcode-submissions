/**
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return       -1 if num is higher than the picked number
 *                1 if num is lower than the picked number
 *               otherwise return 0
 * fun guess(num: Int): Int
 */

class Solution : GuessGame() {

    fun guessNumber(n: Int): Int {
        for (num in 1..n) {
            if (guess(num) == 0) return num
        }
        return n
    }
}
