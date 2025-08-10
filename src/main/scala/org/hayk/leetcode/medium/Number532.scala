package org.hayk.leetcode.medium

/**
 * Number: 532
 * Name: K-diff Pairs in an Array
 * URL: https://leetcode.com/problems/k-diff-pairs-in-an-array/
 */
object Number532 {

  def findPairs(nums: Array[Int], k: Int): Int = {
    var count = 0
    var numSeen = Set[Int]()
    var kDiffPairs = Set[String]()

    for (i <- nums.indices) {
      val num = nums(i)
      if (! numSeen.contains(num)) {
        for (j <- (i + 1) until nums.length) {
          val diff = Math.abs(num - nums(j))
          if (diff == k) {
            val pair = Array(num, nums(j)).sorted.mkString(":")
            if (! kDiffPairs.contains(pair)) {
              kDiffPairs = kDiffPairs + pair
              count += 1
            }
          }
        }
        numSeen = numSeen + num
      }
    }
    count
  }

}
