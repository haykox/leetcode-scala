package org.hayk.leetcode.medium

/**
 * Number: 1438
 * Name: longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit
 * URL: https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/
 */
// Memory Limit Exceeded
// 61 / 63 testcases passed
object Number1438 extends App {

  def longestSubarray(nums: Array[Int], limit: Int): Int = {
    var maxLength = 0

    if (nums.isEmpty)
      return 0
    else if (nums.length == 1)
      return 1

    for (i <- 0 until (nums.length - 1)) {
      var j = i + 1
      var length = 2

      if (Math.abs(nums(i) - nums(j)) > limit) {
        if (length > maxLength)
          maxLength = length

      } else {
        var min = 0
        var max = 0
        if (nums(i) < nums(j)) {
          min = nums(i)
          max = nums(j)
        }
        else {
          min = nums(j)
          max = nums(i)
        }

        var keepGoing = true
        while (j + 1 < nums.length && keepGoing) {
          val next = nums(j + 1)
          if (next < min) {
            if (Math.abs(max - next) > limit) {
              keepGoing = false
              if (length > maxLength)
                maxLength = length
            } else {
              min = next
              length += 1
            }
          } else if (next > max) {
            if (Math.abs(next - min) > limit) {
              keepGoing = false
              if (length > maxLength)
                maxLength = length
            } else {
              max = next
              length += 1
            }
          } else {
            length += 1
          }
          j += 1
        }

        if (length > maxLength)
          maxLength = length
      }
    }

    maxLength
  }

  println(longestSubarray(Array(10,1,2,4,7,2), 5))

}

