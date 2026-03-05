package org.example

class Solution {

    fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {
        var carry = 0
        val dummy = ListNode(0)
        var current = dummy

        var p1 = l1
        var p2 = l2

        while (p1 != null || p2 !=null || carry != 0) {
            val val1 = p1?.`val` ?: 0
            val val2 = p2?.`val` ?: 0
            val sum = val1 + val2 + carry
            carry = if (sum >= 10) 1 else 0
            val nextNode = ListNode(sum % 10)   
            current.next = nextNode

            current = current.next!!

            p1 = p1?.next
            p2 = p2?.next
        }

        return dummy.next
    }
}