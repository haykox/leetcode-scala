package org.hayk.leetcode.easy

/**
 * Number: 257
 * Name: Binary Tree Paths
 * URL: https://leetcode.com/problems/binary-tree-paths/
 */
object Number257 extends App {

  class TreeNode(_value: Int = 0, _left: TreeNode = null, _right: TreeNode = null) {
    var value: Int = _value
    var left: TreeNode = _left
    var right: TreeNode = _right
  }


  def binaryTreePaths(root: TreeNode): List[String] = {
    var paths = List[String]()

    if (root == null)
      paths
    else {
      var leftPaths = binaryTreePaths(root.left)
      var rightPaths = binaryTreePaths(root.right)

      if (leftPaths.isEmpty && rightPaths.isEmpty) {
        return paths :+ root.value.toString
      }

      if (leftPaths.nonEmpty) {
        leftPaths = leftPaths.map(path => s"${root.value}->${path}")
        paths = paths ++ leftPaths
      }

      if (rightPaths.nonEmpty) {
        rightPaths = rightPaths.map(path => s"${root.value}->${path}")
        paths = paths ++ rightPaths
      }
    }

    paths
  }
}

