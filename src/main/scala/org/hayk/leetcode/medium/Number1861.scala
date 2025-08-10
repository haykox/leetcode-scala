package org.hayk.leetcode.medium

/**
 * Number: 1861
 * Name: Rotating The Box
 * URL: https://leetcode.com/problems/rotating-the-box/
 */
object Number1861 extends App {

  val stone = '#'
  val obstacle = '*'
  val space = '.'

  def rotateTheBox(boxGrid: Array[Array[Char]]): Array[Array[Char]] = {

    if (boxGrid.isEmpty)
      return boxGrid

    val maxRow = boxGrid.length - 1
    val maxCol = boxGrid(0).length - 1

    for (row <- 0 to maxRow)
      for (col <- (0 to maxCol).reverse) {
        if (boxGrid(row)(col) == stone) {
          boxGrid(row)(col) = space
          var curCol = col
          while (curCol + 1 <= maxCol && boxGrid(row)(curCol + 1) == space)
            curCol += 1
          boxGrid(row)(curCol) = stone
        }
      }

    var rotatedBoxGrid =  Array[Array[Char]]()
    for (col <- 0 to maxCol) {
      var rotatedRow = Array[Char]()
      for (row <- (0 to maxRow).reverse) {
        rotatedRow = rotatedRow :+ boxGrid(row)(col)
      }
      rotatedBoxGrid = rotatedBoxGrid :+ rotatedRow
    }

    rotatedBoxGrid
  }

}
