package org.hayk.leetcode.medium

/**
 * Number: 539
 * Name: Minimum Time Difference
 * URL: https://leetcode.com/problems/minimum-time-difference/
 */
// Memory Limit Exceeded
// 114 / 116 testcases passed
object Number539 {

  def findMinDifference(timePoints: List[String]): Int = {

    var minDiff = Int.MaxValue

    val dayMinutes = 24 * 60

    for (i <- 0 until (timePoints.length - 1)) {
      val time1TotalMins = getTotalMins(timePoints(i))
      for (j <- (i + 1) until timePoints.length) {
        val time2TotalMins = getTotalMins(timePoints(j))

        val absDiff1 = Math.abs(time1TotalMins - time2TotalMins)
        val absDiff2 = dayMinutes - absDiff1
        val diff = Math.min(absDiff1, absDiff2)

        if (diff < minDiff)
          minDiff = diff
      }
    }

    minDiff
  }

  def getTotalMins(timePoint: String): Int = {
    var time = timePoint.split(":")
    var timeHours = time(0).toInt
    var timeMins = time(1).toInt
    timeHours * 60 + timeMins
  }

}
