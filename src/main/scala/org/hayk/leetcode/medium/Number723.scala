package org.hayk.leetcode.medium

/**
 * Number: 723
 * Name: Candy Crush
 * URL: https://leetcode.com/problems/candy-crush/
 */
object Number723 extends App {

  def candyCrush(board: Array[Array[Int]]): Array[Array[Int]] = {
    if (board.isEmpty)
      return board

    var cells = cellsToCrush(board)

    while (cells.nonEmpty) {
      crushBoard(board, cells)
      cells = cellsToCrush(board)
    }

    board
  }

  private def cellsToCrush(board: Array[Array[Int]]): Set[String] = {
    val maxRow = board.length - 1
    val maxCol = board(0).length - 1

    var cellsToCrush = Set[String]()

    for (row <- 0 to maxRow)
      for (col <- 0 to maxCol) {
        val candy = board(row)(col)

        if (candy != 0) {
          var curCol = col
          while (curCol < maxCol && board(row)(curCol + 1) == candy)
            curCol += 1

          if (curCol - col > 1) {
            for (c <- col to curCol)
              cellsToCrush += cell(row, c) // add cell to be crushed
          }

          var curRow = row
          while (curRow < maxRow && board(curRow + 1)(col) == candy)
            curRow += 1

          if (curRow - row > 1) {
            for (r <- row to curRow)
              cellsToCrush += cell(r, col) // add cell to be crushed
          }
        }
      }

    cellsToCrush
  }

  private def crushBoard(board: Array[Array[Int]], cellsToCrush: Set[String]): Unit = {
    val maxRow = board.length - 1
    val maxCol = board(0).length - 1

    for (col <- 0 to maxCol)
      for (row <- (0 to maxRow).reverse) {
        if (cellsToCrush.contains(cell(row, col))) {
          board(row)(col) = 0

        } else {
          var curRow = row
          while (curRow + 1 <= maxRow && board(curRow + 1)(col) == 0)
            curRow += 1

          if (curRow > row) {
            board(curRow)(col) = board(row)(col)
            board(row)(col) = 0
          }
        }
      }
  }

  private def cell(row: Int, col: Int): String = s"${row},${col}"


  val board = Array(
    Array(110,5,112,113,114),
    Array(210,211,5,213,214),
    Array(310,311,3,313,314),
    Array(410,411,412,5,414),
    Array(5,1,512,3,3),
    Array(610,4,1,613,614),
    Array(710,1,2,713,714),
    Array(810,1,2,1,1),
    Array(1,1,2,2,2),
    Array(4,1,4,4,1014))

  println(candyCrush(board))

}
