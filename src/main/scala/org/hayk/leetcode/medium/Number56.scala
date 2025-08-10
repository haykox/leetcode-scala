package org.hayk.leetcode.medium

/**
 * Number: 56
 * Name: Merge Intervals
 * URL: https://leetcode.com/problems/merge-intervals/
 */
object Number56 extends App {

  def merge(intervals: Array[Array[Int]]): Array[Array[Int]] = {
    var result = Array[Array[Int]]()

    if (intervals.isEmpty)
      return result

    val sortedIntervals = intervals.sortBy(_(0))

    var curInterval = sortedIntervals(0)
    for (interval <- sortedIntervals.tail) {
      if (interval(0) > curInterval(1)) {
        result = result :+ curInterval
        curInterval = interval

      } else {
        if (interval(1) > curInterval(1))
          curInterval(1) = interval(1)
      }
    }

    result = result :+ curInterval

    result
  }
}
