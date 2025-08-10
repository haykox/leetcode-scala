package org.hayk.leetcode.medium

/**
 * Number: 3
 * Name: Longest Substring Without Repeating Characters
 * URL: https://leetcode.com/problems/longest-substring-without-repeating-characters/
 */
object Number3 extends App {

  def lengthOfLongestSubstring(s: String): Int = {

    var maxLength = 0

    for (i <- (0 until s.length)) {
      var j = i
      var length = 0
      var set = Set[Char]()

      while (j < s.length && ! set.contains(s(j))) {
        set = set + s(j)
        length += 1
        j += 1
      }

      if (length > maxLength)
        maxLength = length
    }


    maxLength
  }
//  println("d".substring(0, 1))
}
