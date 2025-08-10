package org.hayk.leetcode.easy

/**
 * Number: 206
 * Name: Reverse Linked List
 * URL: https://leetcode.com/problems/reverse-linked-list/
 */
object Number206 extends App {

  class ListNode(_x: Int = 0, _next: ListNode = null) {
    var next: ListNode = _next
    var x: Int = _x
  }

  def reverseList(head: ListNode): ListNode = {
    if (head == null)
      return head

    var reverse = new ListNode(head.x, null)

    var curHead = head
    while (curHead.next != null) {
      curHead = curHead.next
      reverse = new ListNode(curHead.x, reverse)
    }

    reverse
  }

}

