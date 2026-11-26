/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
fun reverseList(head: ListNode?): ListNode? {
    if (head?.`val` == null) return null
    var current = head
    val n = mutableListOf<Int>()
    while (current != null) {
        n.add(current.`val`)
        current = current.next
    }
    val reversed = n.reversed()

    val dummy = ListNode(reversed.first())
    var a = dummy
    for (i in 1 until reversed.size) {
        a.next = ListNode(reversed[i])
        a = a.next!!
    }
    return dummy
}
}
