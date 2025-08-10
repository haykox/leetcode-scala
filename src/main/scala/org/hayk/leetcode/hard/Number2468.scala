package org.hayk.leetcode.hard

/**
 * Number: 2468
 * Name: Split Message Based on Limit
 * URL: https://leetcode.com/problems/split-message-based-on-limit/
 */
object Number2468 {

  def splitMessage(message: String, limit: Int): Array[String] = {

    val msgLength = message.length
    var numParts = 1
    var totalIndexLength = 1

    while (numParts * limit < totalNumChars(numParts, msgLength, totalIndexLength)) {
      if (numDigits(numParts) * 2 + 3 > limit)
        return Array()
      numParts += 1
      totalIndexLength += numDigits(numParts)
    }

    var result = Array[String]()

    var msgIndex = 0
    for (i <- 1 to numParts) {
      val suffix = s"<$i/$numParts>"
      val subStrLength = limit - suffix.length
      var endIndex = msgIndex + subStrLength
      if (endIndex > message.length)
        endIndex = message.length
      val msgSubstr = message.substring(msgIndex, endIndex)
      msgIndex = endIndex
      result = result :+ (msgSubstr + suffix)
    }

    result
  }

  def numDigits(number: Int): Int = number.toString.length

  def totalNumChars(numParts: Int, msgLength: Int, totalIndexLength: Int): Int =
    msgLength + numParts * (numDigits(numParts) + 3) + totalIndexLength

}
