package org.hayk.leetcode.easy

/**
 * Number: 2169
 * Name: Count Operations to Obtain Zero
 * URL: https://leetcode.com/problems/count-operations-to-obtain-zero/
 */
object Number2169 {

  def countOperations(num1: Int, num2: Int): Int = {
    countOperations(num1, num2, 0)
  }

  def countOperations(num1: Int, num2: Int, count: Int): Int = {
    if (num1 == 0 || num2 == 0)
      count
    else {
      if (num1 >= num2)
        countOperations(num1 - num2, num2, count + 1)
      else
        countOperations(num1, num2 - num1, count + 1)
    }
  }

}

