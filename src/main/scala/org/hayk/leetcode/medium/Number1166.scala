package org.hayk.leetcode.medium

/**
 * Number: 1166
 * Name: Design File System
 * URL: https://leetcode.com/problems/design-file-system/
 */
object Number1166 extends App {

}

class FileSystem() {

  var paths = Map[String, Int]()

  def createPath(path: String, value: Int): Boolean = {
    var folders = path.split("/")
    folders = folders.slice(1, folders.length)

    var result = true

    if (folders.length == 1) {
      val newPath = s"/${folders(0)}"
      if (paths.contains(newPath))
        result = false
      else
        paths += newPath -> value
      return result
    }

    var curPath = ""
    var parentPathExists = true
    var i = 0
    while (i < folders.length - 1 && parentPathExists) {
      curPath = s"${curPath}/${folders(i)}"
      if (! paths.contains(curPath)) {
        parentPathExists = false
      }
      i += 1
    }
    if (parentPathExists) {
      curPath = s"${curPath}/${folders(i)}"
      if (paths.contains(curPath)) {
        result = false
      } else {
        paths += curPath -> value
        result = true
      }
    } else {
      result = false
    }


    result
  }

  def get(path: String): Int = {
    paths.getOrElse(path, -1)
  }

}
