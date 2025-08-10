package org.hayk.leetcode.medium

/**
 * Number: 200
 * Name: Number of Islands
 * URL: https://leetcode.com/problems/number-of-islands/
 */
object Number200 extends App {

  def numIslands(grid: Array[Array[Char]]): Int = {
    var count = 0

    for (row <- grid.indices) {
      for (col <- grid(row).indices) {
        if (grid(row)(col) == '1') {
          coverLand(grid, row, col)
          count += 1
        }
      }
    }

    count
  }

  def coverLand(grid: Array[Array[Char]], row: Int, col: Int): Unit = {
    if (grid(row)(col) != '1')
      return

    grid(row)(col) = '2'

    if (col - 1 >= 0)
      coverLand(grid, row, col - 1)

    if (row - 1 >= 0)
      coverLand(grid, row - 1, col)

    if (col + 1 < grid(row).length)
      coverLand(grid, row, col + 1)

    if (row + 1 < grid.length)
      coverLand(grid, row + 1, col)
  }
}
