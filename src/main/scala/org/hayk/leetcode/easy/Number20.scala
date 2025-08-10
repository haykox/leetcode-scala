package org.hayk.leetcode.easy

import scala.collection.immutable.Stack

/**
 * Number: 20
 * Name: Valid Parentheses
 * URL: https://leetcode.com/problems/valid-parentheses/
 */
object Number20 extends App {

  val bracketMap = Map(')' -> '(', '}' -> '{', ']' -> '[')

  def isValid(s: String): Boolean = {
    var stack = Stack[Char]()

    for (bracket <- s) {
      if (!bracketMap.contains(bracket))
        stack = stack.push(bracket)
      else {
        val openingBracket = bracketMap.getOrElse(bracket, "")
        val result = stack.pop2
        if (result._1 != openingBracket)
          return false
        else
          stack = result._2
      }
    }

    if (stack.isEmpty)
      true
    else false
  }

  assert(isValid("()"))
  assert(isValid("()[]{}"))
  assert(!isValid("(]"))
  assert(isValid("([])"))
}

