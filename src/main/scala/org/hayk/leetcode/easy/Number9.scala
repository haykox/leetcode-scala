package org.hayk.leetcode.easy

/**
 * Number: 9
 * Name: Palindrome Number
 * URL: https://leetcode.com/problems/palindrome-number/
 */
object Number9 {
  def isPalindrome(x: Int): Boolean = {
    val xStr = x.toString
    if (xStr == xStr.reverse)
      true
    else false
  }
}

