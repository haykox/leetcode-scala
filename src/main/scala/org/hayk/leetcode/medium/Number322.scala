package org.hayk.leetcode.medium

/**
 * Number: 322
 * Name: Coin Change
 * URL: https://leetcode.com/problems/coin-change/
 */
// Time Limit Exceeded
// 39 / 189 testcases passed
object Number322 extends App {

  def coinChange(coins: Array[Int], amount: Int): Int = {
    val sorted = coins.sorted.reverse

    var minNumber = Int.MaxValue

    for (i <- sorted.indices) {
      val quotient = amount / sorted(i)
      val remainder = amount % sorted(i)
//      println(s"$amount = $quotient x ${sorted(i)} + $remainder")

      if (remainder == 0) {
        minNumber = Math.min(minNumber, quotient)
      } else {
          for (j <- 0 until quotient) {
            val remainderCount = coinChange(sorted.slice(i + 1, sorted.length), j * sorted(i) + remainder)
            if (remainderCount != -1) {
              minNumber = Math.min(minNumber, quotient - j + remainderCount)
            }
          }
      }
    }

    if (minNumber == Int.MaxValue)
      -1
    else minNumber
  }

  coinChange(Array(419, 408, 186, 83), 6249)
}
