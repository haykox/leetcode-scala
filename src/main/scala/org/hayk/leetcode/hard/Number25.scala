package org.hayk.leetcode.hard

/**
 * Number: 25
 * Name: Reverse Nodes in k-Group
 * URL: https://leetcode.com/problems/reverse-nodes-in-k-group
 */
object Number25 extends App {

  def reverseKGroup(head: ListNode, k: Int): ListNode = {
    if (head == null || k == 0)
      return null

    var curNode = head
    var groupStart = new ListNode(curNode.x, null)
    var groupEnd = groupStart

    var count = 1

    while (curNode.next != null && count < k) {
      count += 1
      curNode = curNode.next
      groupStart = new ListNode(curNode.x, groupStart)
    }

    if (count == k) {
      groupEnd.next = reverseKGroup(curNode.next, k)
    } else {
      return head
    }

    groupStart
  }
}

class ListNode(_x: Int = 0, _next: ListNode = null) {
  var next: ListNode = _next
  var x: Int = _x
}