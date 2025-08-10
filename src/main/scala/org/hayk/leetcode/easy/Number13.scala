package org.hayk.leetcode.easy

/**
 * Number: 13
 * Name: Roman to Integer
 * URL: https://leetcode.com/problems/roman-to-integer/
 */
object Number13 {

  val map = Map('I' -> 1, 'V' -> 5, 'X' -> 10, 'L' -> 50, 'C' -> 100, 'D' -> 500, 'M' -> 1000)
  val noNext = Set('V', 'L', 'D', 'M')
  val extraMap = Map("IV" -> 4, "IX" -> 9, "XL" -> 40, "XC" -> 90, "CD" -> 400, "CM" -> 900)

  def romanToInt(s: String): Int = {

    var number = 0

    var i = 0
    while (i < s.length - 1) {
      val letter = s(i)

      if (noNext.contains(letter)) {
        number += map.getOrElse(letter, 0)
      } else {
        val nextLetter = s(i + 1)
        val key = s"$letter$nextLetter"
        if (extraMap.contains(key)) {
          number += extraMap.getOrElse(key, 0)
          i += 1
        } else
          number += map.getOrElse(letter, 0)
      }

      i += 1
    }

    if (i == s.length - 1)
      number += map.getOrElse(s(i), 0)

    number
  }

}

