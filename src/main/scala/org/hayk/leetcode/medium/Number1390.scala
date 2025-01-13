package org.hayk.leetcode.medium

/**
 * Number: 1390
 * Name: Four Divisors
 * URL: https://leetcode.com/problems/four-divisors
 */
object Number1390 {
  def sumFourDivisors(nums: Array[Int]): Int = {
    val maxDivisors = 4
    nums.foldLeft(0)((acc, num) => {
      var divisors = Array[Int]()
      val middle = num / 2
      var i = 1
      while (i <= middle && divisors.length < maxDivisors) {
        if (num % i == 0)
          divisors = divisors :+ i
        i += 1
      }

      if (divisors.length == maxDivisors - 1)
        acc + divisors.sum + num
      else acc
    })
  }
}
