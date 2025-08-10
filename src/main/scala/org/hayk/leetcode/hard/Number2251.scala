package org.hayk.leetcode.hard

/**
 * Number: 2251
 * Name: Number of Flowers in Full Bloom
 * URL: https://leetcode.com/problems/number-of-flowers-in-full-bloom/
 */
// Memory Limit Exceeded
// 51 / 53 testcases passed
object Number2251 {

  def fullBloomFlowers(flowers: Array[Array[Int]], people: Array[Int]): Array[Int] = {
    var numFlowers = Array[Int]()

    for (time <- people) {
      var count = 0
      for (flower <- flowers) {
        if (flower(0) <= time && time <= flower(1)) {
          count += 1
        }
      }

      numFlowers = numFlowers :+ count

    }

    numFlowers
  }

}
