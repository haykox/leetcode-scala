package org.hayk.leetcode.hard

/**
 * Number: 68
 * Name: Text Justification
 * URL: https://leetcode.com/problems/text-justification
 */
object Number68 {
  def fullJustify(words: Array[String], maxWidth: Int): List[String] = {
    var lines = List[String]()
    var curLine = Array[String]()

    for (word <- words) {
      if ((curLine :+ word).mkString(" ").length > maxWidth) {
        lines = lines :+ justifyLine(curLine, maxWidth)
        curLine = Array()
      }
      curLine = curLine :+ word
    }

    lines :+ justifyLastLine(curLine, maxWidth)
  }

  private def justifyLine(line: Array[String], maxWidth: Int): String = {
    val totalSpace = maxWidth - line.mkString.length
    if (line.length == 1) {
      line(0) + " " * totalSpace
    } else {
      val gapSize = totalSpace / (line.length - 1)
      val extraSpace = totalSpace % (line.length - 1)
      for (i <- 0 until extraSpace)
        line(i) = line(i) + " "
      line.mkString(" " * gapSize)
    }
  }

  private def justifyLastLine(line: Array[String], maxWidth: Int): String = {
    val lineStr = line.mkString(" ")
    val tailSpace = maxWidth - lineStr.length
    lineStr + " " * tailSpace
  }
}

