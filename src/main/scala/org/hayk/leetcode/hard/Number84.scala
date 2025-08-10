package org.hayk.leetcode.hard

/**
 * Number: 84
 * Name: Largest Rectangle In histogram
 * URL: https://leetcode.com/problems/largest-rectangle-in-histogram
 */

// Time Limit Exceeded
// 94 / 99 testcases passed
object Number84 {

  def largestRectangleArea(heights: Array[Int]): Int = {
    var maxArea = 0
    val maxHeight = heights.max

    for (height <- 1 to maxHeight) {
      val curMaxArea = getMaxAreaForHeight(heights, height)
      if (curMaxArea > maxArea)
        maxArea = curMaxArea
    }

    maxArea
  }

  def getMaxAreaForHeight(heights: Array[Int], height: Int): Int = {
    var maxArea = 0

    var curMaxArea = 0
    for (curHeight <- heights) {
      if (curHeight >= height)
        curMaxArea += height
      else {
        if (curMaxArea > maxArea)
          maxArea = curMaxArea
        curMaxArea = 0
      }
    }

    if (curMaxArea > maxArea)
      maxArea = curMaxArea

    maxArea
  }

}
