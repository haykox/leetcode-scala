package org.hayk.leetcode.medium

import scala.collection.immutable.Stack

/**
 * Number: 71
 * Name: Simplify Path
 * URL: https://leetcode.com/problems/simplify-path/
 */
object Number71 extends App {

  def simplifyPath(path: String): String = {
    var list = List[String]()

    val folders = path.split("/+")

    for (folder <- folders)
      if (folder == "..")
        if (list.nonEmpty)
          list = list.tail
      else if (folder != "." && folder != "")
          list = folder +: list

    "/" + list.reverse.mkString("/")
  }

}
