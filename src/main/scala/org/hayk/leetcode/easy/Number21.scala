package org.hayk.leetcode.easy

/**
 * Number: 21
 * Name: Merge Two Sorted Lists
 * URL: https://leetcode.com/problems/merge-two-sorted-lists/
 */
object Number21 {

  def mergeTwoLists(list1: ListNode, list2: ListNode): ListNode = {
    var listA = list1
    var listB = list2

    var result: ListNode = null

    if (listA == null && listB == null)
      return result

    val aValue = if (listA != null) listA.x else Int.MaxValue
    val bValue = if (listB != null) listB.x else Int.MaxValue

    if (aValue < bValue) {
      result = listA
      listA = listA.next
    } else {
      result = listB
      listB = listB.next
    }

    var curNode = result
    while (listA != null || listB != null) {

      val aValue = if (listA != null) listA.x else Int.MaxValue
      val bValue = if (listB != null) listB.x else Int.MaxValue

      if (aValue < bValue) {
        curNode.next = listA
        listA = listA.next
      } else {
        curNode.next = listB
        listB = listB.next
      }
      curNode = curNode.next
    }

    result
  }

}

class ListNode(_x: Int = 0, _next: ListNode = null) {
  var next: ListNode = _next
  var x: Int = _x
}