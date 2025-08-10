package org.hayk.leetcode.easy

/**
 * Number: 121
 * Name: Best Time to Buy and Sell Stock
 * URL: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 */
// Memory Limit Exceeded
// 201 / 212 testcases passed
object Number121 {

  def maxProfit(prices: Array[Int]): Int = {
    var maxProfit = 0

    for (i <- 0 until (prices.length - 1)) {
      for (j <- ((i + 1) until prices.length)) {
        val profit = prices(j) - prices(i)
        if (profit > maxProfit)
          maxProfit = profit
      }
    }
    maxProfit
  }

}

