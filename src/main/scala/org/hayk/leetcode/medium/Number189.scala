package org.hayk.leetcode.medium

/**
 * Number: 189
 * Name: Rotate Array
 * URL: https://leetcode.com/problems/rotate-array/
 */
object Number189 extends App {

  def rotate(nums: Array[Int], k: Int): Unit = {
    val n = k % nums.length

    for (t <- 1 to n) {
      val lastNum = nums(nums.length - 1)
      for (i <- (0 until (nums.length - 1)).reverse) {
        nums(i + 1) = nums(i)
      }
      nums(0) = lastNum
    }
  }

}
