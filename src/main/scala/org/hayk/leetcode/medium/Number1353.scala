package org.hayk.leetcode.medium

/**
 * Number: 1353
 * Name: maximum-number-of-events-that-can-be-attended
 * URL: https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended/
 */
// Wrong Answer
// 34 / 45 testcases passed
object Number1353 extends App {

  def maxEvents(events: Array[Array[Int]]): Int = {
    val sorted = events.sortWith(
      (e1, e2) =>
        if (e1(0) < e2(0)) true
        else if (e1(0) == e2(0)) {
          if (e1(1) < e2(1)) true
          else false
        }
        else false)

    println(sorted.map(_.toList).toList)

    var numEvents = 1
    var lastDay = sorted(0)(0)
    for (event <- sorted.tail) {
      if (event(0) <= lastDay) {
        if (event(1) > lastDay) {
          numEvents += 1
          lastDay += 1
        }
      } else {
        numEvents += 1
        lastDay = event(0)
      }
    }

    numEvents
  }

  println(maxEvents(Array(Array(1,2), Array(1,2), Array(3,3), Array(1,5), Array(1,5))))

}
