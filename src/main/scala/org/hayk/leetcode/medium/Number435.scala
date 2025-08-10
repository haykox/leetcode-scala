package org.hayk.leetcode.medium

/**
 * Number: 435
 * Name: Non-overlapping Intervals
 * URL: https://leetcode.com/problems/non-overlapping-intervals/
 */
object Number435 extends App {

  def eraseOverlapIntervals(intervals: Array[Array[Int]]): Int = {
    if (intervals.isEmpty || intervals.length == 1)
      return 0

    var sorted = intervals.sortWith(
      (i1, i2) => if (i1(0) != i2(0)) i1(0) < i2(0) else i1(1) < i2(1))

    var count = 0

    var current = sorted(0)
    for (i <- 1 until sorted.length) {
      val next = sorted(i)
      if (next(0) >= current(1)) {
        current = next
      } else {
        if (next(1) < current(1)) {
          current = next
        }
        count += 1
      }
    }
    count
  }

  println(eraseOverlapIntervals(Array(Array(1,100),Array(11,22),Array(1,11),Array(2,12))))
}

