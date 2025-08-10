package org.hayk.leetcode.medium

import scala.util.control.Breaks._

/**
 * Number: 79
 * Name: Word Search
 * URL: https://leetcode.com/problems/word-search/
 */
object Number79 extends App {

  def exist(board: Array[Array[Char]], word: String): Boolean = {
    var wordExists = false

    breakable {
      for (i <- board.indices)
        for (j <- board(i).indices)
          if (existsAt(i, j, board, word)) {
            wordExists = true
            break
          }
    }

    wordExists
  }

  def existsAt(i: Int, j: Int, board: Array[Array[Char]], word: String): Boolean = {
    if (word.isEmpty)
      return true

    if (i < 0 || i >= board.length || j < 0 || j >= board(i).length)
      return false

    if (board(i)(j) != word(0))
      return false

    val letter = board(i)(j)
    board(i)(j) = '#'
    val substring = word.slice(1, word.length)

    if (existsAt(i, j + 1, board, substring))
      return true

    if (existsAt(i + 1, j, board, substring))
      return true

    if (existsAt(i, j - 1, board, substring))
      return true

    if (existsAt(i - 1, j, board, substring))
      return true

    board(i)(j) = letter

    false
  }

}
