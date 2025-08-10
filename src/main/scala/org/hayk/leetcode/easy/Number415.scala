package org.hayk.leetcode.easy

/**
 * Number: 415
 * Name: Add Strings
 * URL: https://leetcode.com/problems/add-strings/
 */
object Number415 extends App {

  def addStrings(num1: String, num2: String): String = {
    var sum = ""

    var remainder: Int = 0
    var i = num1.length - 1
    var j = num2.length - 1
    while (i >= 0 || j >= 0) {
      val digit1: Int = if (i < 0) 0 else num1(i).toString.toInt
      val digit2: Int = if (j < 0) 0 else num2(j).toString.toInt
      val digitSum: Int = digit1 + digit2 + remainder
      val result: Int = digitSum % 10
      remainder = digitSum / 10

      sum = s"$result$sum"

      i -= 1
      j -= 1
    }

    if (remainder == 1)
      sum = s"1$sum"

    sum
  }

}

