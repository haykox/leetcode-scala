package org.hayk.leetcode.medium

/**
 * Number: 3034
 * Name: Number of Subarrays That Match a pattern I
 * URL: https://leetcode.com/problems/number-of-subarrays-that-match-a-pattern-i
 */
object Number3034 extends App {

  def countMatchingSubarrays(nums: Array[Int], pattern: Array[Int]): Int = {
    var count = 0

    for (i <- nums.indices) {
      var j = 0
      var curIndex = i
      while (j < pattern.length
        && (curIndex + 1) < nums.length
        && conditionHolds(pattern(j), nums(curIndex), nums(curIndex + 1))) {
        j += 1
        curIndex += 1
      }
      if (j == pattern.length)
        count += 1
    }

    count
  }

  private def conditionHolds(patEL: Int, num1: Int, num2: Int): Boolean = patEL match {
    case -1 => num2 < num1
    case 0 => num2 == num1
    case 1 => num2 > num1
  }

}
