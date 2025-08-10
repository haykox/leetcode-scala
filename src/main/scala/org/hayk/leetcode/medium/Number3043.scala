package org.hayk.leetcode.medium

/**
 * Number: 3043
 * Name: Find the Length of the Longest Common Prefix
 * URL: https://leetcode.com/problems/find-the-length-of-the-longest-common-prefix/
 */
// Time Limit Exceeded
// 712 / 718 testcases passed
object Number3043 extends App {

  def longestCommonPrefix(arr1: Array[Int], arr2: Array[Int]): Int = {
    var curMaxLength = 0
    var num1Str = ""
    var num2Str = ""
    var i = 0
    var j = 0
    var curLength = 0
    var break = false
    for (num1 <- arr1) {
      num1Str = num1.toString
      for (num2 <- arr2) {
        num2Str = num2.toString
        i = 0
        j = 0
        curLength = 0
        break = false
        while (i < num1Str.length && j < num2Str.length && !break) {
          if (num1Str(i) == num2Str(j)) {
            curLength += 1
            i += 1
            j += 1
          } else break = true
        }
        curMaxLength = Math.max(curMaxLength, curLength)
      }
    }
    curMaxLength
  }

}
