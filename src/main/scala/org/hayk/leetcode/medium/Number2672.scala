package org.hayk.leetcode.medium

/**
 * Number: 2672
 * Name: Number Of Adjacent Elements With The Same Color
 * URL: https://leetcode.com/problems/number-of-adjacent-elements-with-the-same-color/
 */
object Number2672 extends App {

  def colorTheArray(n: Int, queries: Array[Array[Int]]): Array[Int] = {
    var result = Array.fill(queries.length)(0)
    var numPairs = 0
    var colors = Array.fill(n)(0)

    for (i <- queries.indices) {
      val query = queries(i)
      val index = query(0)
      val newColor = query(1)
      val oldColor = colors(index)

      if (newColor == oldColor)
        result(i) = numPairs
      else {
        if (index > 0 && colors(index - 1) != 0) {
          val leftColor = colors(index - 1)
          if (leftColor == oldColor)
            numPairs -= 1
          else if (leftColor == newColor)
            numPairs += 1
        }

        if (index < n - 1 && colors(index + 1) != 0) {
          val rightColor = colors(index + 1)
          if (rightColor == oldColor)
            numPairs -= 1
          else if (rightColor == newColor)
            numPairs += 1
        }

        result(i) = numPairs
        colors(index) = newColor
      }
    }

    result
  }

}
