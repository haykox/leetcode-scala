package org.hayk.leetcode.hard

/**
 * Number: 546
 * Name: Remove Boxes
 * URL: https://leetcode.com/problems/remove-boxes/
 */
// Memory Limit Exceeded
// 20 / 63 testcases passed
object Number546 {

  def removeBoxes(boxes: Array[Int]): Int = {

    getMaxPoints(0, boxes.length - 1, 0, boxes)

  }

  def getMaxPoints(start: Int, end: Int, repeat: Int, boxes: Array[Int]): Int = {

    if (start > end)
      return 0

    var j = end
    var k = repeat
    while (start < j && boxes(j) == boxes(j - 1)) {
      j -= 1
      k += 1
    }

    var maxPoints = getMaxPoints(start, j - 1, 0, boxes) + (k + 1) * (k + 1)

    for (m <- start until j) {
      if (boxes(m) == boxes(j)) {
        val curMax = getMaxPoints(m + 1, j - 1, 0, boxes) + getMaxPoints(start, m, k + 1, boxes)
        maxPoints = Math.max(maxPoints, curMax)
      }
    }

    maxPoints
  }

}
