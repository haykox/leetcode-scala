package org.hayk.leetcode.hard

/**
 * Number: 3045
 * Name: Count Prefix and Suffix Pairs II
 * URL: https://leetcode.com/problems/count-prefix-and-suffix-pairs-ii/
 */

// Memory Limit Exceeded
// 591 / 597 testcases passed
object Number3045 {

  def countPrefixSuffixPairs(words: Array[String]): Long = {
    var count = 0

    for (i <- words.indices) {
      for (j <- (i + 1) until words.length) {
        if (isPrefixAndSuffix(words(i), words(j)))
          count += 1
      }
    }

    count
  }

  def isPrefixAndSuffix(str1: String, str2: String): Boolean = {
    str2.startsWith(str1) && str2.endsWith(str1)
  }

}
