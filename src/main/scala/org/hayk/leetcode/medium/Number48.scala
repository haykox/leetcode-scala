package org.hayk.leetcode.medium

/**
 * Number: 48
 * Name: Rotate Image
 * URL: https://leetcode.com/problems/rotate-image/
 */
object Number48 {

  def rotate(matrix: Array[Array[Int]]): Unit = {
    val centerIndex = Math.ceil(matrix.length / 2f).toInt
    val maxRow = matrix.length - 1

    for (startRow <- (0 until centerIndex)) {
      val startCol = startRow
      val endRow = maxRow - startRow
      val endCol = endRow

      var i = 0
      for (j <- (startCol until endCol)) {
        val topLeftCell = matrix(startRow)(j)
        val topRightCell = matrix(startRow + i)(endCol)
        val bottomRightCell = matrix(endRow)(endCol - i)
        val bottomLeftCell = matrix(endRow - i)(startCol)

        matrix(startRow + i)(endCol) = topLeftCell
        matrix(endRow)(endCol - i) = topRightCell
        matrix(endRow - i)(startCol) = bottomRightCell
        matrix(startRow)(j) = bottomLeftCell

        i += 1
      }
    }
  }

}

