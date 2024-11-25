package org.hayk.leetcode.medium

/**
 * Number: 2
 * Name: Add Two Numbers
 * URL: https://leetcode.com/problems/add-two-numbers
 */
object Number2 {

  def addTwoNumbers(l1: ListNode, l2: ListNode): ListNode = {
    var result = List[Int]()

    var prevDecimal = 0
    var curL1 = l1
    var curL2 = l2

    while (curL1 != null || curL2 != null) {
      val l1Digit = if (curL1 != null) curL1.x else 0
      val l2Digit = if (curL2 != null) curL2.x else 0
      val sum = l1Digit + l2Digit + prevDecimal
      result = result :+ sum % 10
      prevDecimal = sum / 10
      curL1 = if (curL1 != null) curL1.next else null
      curL2 = if (curL2 != null) curL2.next else null
    }

    if (prevDecimal == 1)
      result = result :+ 1

    var resultNode: ListNode = null

    result
      .reverse
      .foreach { digit =>
        resultNode = ListNode(digit, resultNode)
      }

    resultNode
  }

  case class ListNode(_x: Int = 0, _next: ListNode = null) {
    var x: Int = _x
    var next: ListNode = _next
  }

  implicit class ListNodeOps(number: Array[Int]) {
    def asListNode: ListNode =
      if (number.isEmpty) null else ListNode(number.head, number.tail.asListNode)
  }

}
