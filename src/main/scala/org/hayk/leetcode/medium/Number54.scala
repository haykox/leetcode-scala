package org.hayk.leetcode.medium

/**
 * Number: 54
 * Name: Spiral Matrix
 * URL: https://leetcode.com/problems/spiral-matrix/
 */
object Number54 extends App {

  def spiralOrder(matrix: Array[Array[Int]]): List[Int] = {
    var result = List[Int]()

    if (matrix.isEmpty) return result

    val numRows = matrix.size
    val numCol = matrix(0).size

    val maxStartRow = Math.ceil(numRows / 2f)
    val maxStartCol = Math.ceil(numCol / 2f)

    var startRow = 0
    var startCol = 0
    var endRow = numRows - 1
    var endCol = numCol - 1
    while (startRow < maxStartRow && startCol < maxStartCol) {
      val topCols = startCol to endCol
      if (topCols.isEmpty) return result
      for (col <- topCols)
        result = result :+ matrix(startRow)(col)

      val rightRows = (startRow + 1) to endRow;
      if (rightRows.isEmpty) return result
      for (row <- rightRows)
        result = result :+ matrix(row)(endCol)

      val bottomCols = (startCol until endCol).reverse
      if (bottomCols.isEmpty) return result
      for (col <- bottomCols)
        result = result :+ matrix(endRow)(col)

      val leftRows = ((startRow + 1) until endRow).reverse
      if (leftRows.isEmpty) return result
      for (row <- leftRows)
        result = result :+ matrix(row)(startCol)

      startRow += 1
      startCol += 1
      endRow -= 1
      endCol -= 1
    }

    result
  }

  println(spiralOrder(Array(Array(1,2,3),Array(4,5,6),Array(7,8,9))));
  println(spiralOrder(Array(Array(1,2,3,4),Array(5,6,7,8),Array(9,10,11,12))));

}
