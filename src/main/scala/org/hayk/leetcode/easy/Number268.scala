package org.hayk.leetcode.easy

/**
 * Number: 268
 * Name: Missing Number
 * URL: https://leetcode.com/problems/missing-number/
 */
object Number268 {

  def missingNumber(nums: Array[Int]): Int = {
    val n = nums.length
    val expectedSum = n * (n + 1) / 2
    val actualSum = nums.sum
    expectedSum - actualSum
  }

}

