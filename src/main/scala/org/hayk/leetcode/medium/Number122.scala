package org.hayk.leetcode.medium

import scala.util.control.Breaks._

/**
 * Number: 122
 * Name: Best Time to Buy and Sell Stock II
 * URL: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
 */
object Number122 extends App {

  def maxProfit(prices: Array[Int]): Int = {

    if (prices.length == 2)
      return Math.max(0, prices(1) - prices(0))

    var profit = 0

    for (i <- 1 until (prices.length - 1)) {
      val head = prices.slice(0, i + 1)
      val tail = prices.slice(i, prices.length)
      val curMax = maxProfit(head) + maxProfit(tail)
      profit = Math.max(profit, curMax)
    }

    profit
  }

}
