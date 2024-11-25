package org.hayk.leetcode.medium

import org.hayk.leetcode.medium.Number2._
import org.scalatest.flatspec.AnyFlatSpec

class Number2_Test extends AnyFlatSpec {

  "Number Addition" should "handle typical numbers" in {
    assert(
      addTwoNumbers(
        Array(2, 4, 3).asListNode, Array(5, 6, 4).asListNode)
          == Array(7, 0, 8).asListNode
    )
  }

  it should "handle zeros" in {
    assert(
      addTwoNumbers(
        Array(0).asListNode, Array(0).asListNode)
          == Array(0).asListNode
    )
  }

  it should "handle big numbers" in {
    assert(
      addTwoNumbers(
        Array(9, 9, 9, 9, 9, 9, 9).asListNode, Array(9, 9, 9, 9).asListNode)
          == Array(8, 9, 9, 9, 0, 0, 0, 1).asListNode
    )
  }
}
