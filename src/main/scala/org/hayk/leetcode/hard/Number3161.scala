package org.hayk.leetcode.hard

/**
 * Number: 3161
 * Name: Block Placement Queries
 * URL: https://leetcode.com/problems/block-placement-queries/
 */

// Memory Limit Exceeded
// 738 / 744 testcases passed
object Number3161 extends App {

  def getResults(queries: Array[Array[Int]]): List[Boolean] = {
    var results = List[Boolean]()
    var blocks = List[Int](0)

    for (query <- queries) {
      if (query(0) == 1) {
        blocks = query(1) +: blocks
        blocks = blocks.sorted
      } else {
        val limit = query(1)
        val block = query(2)

        var blks = blocks
        var searching = true
        var registered = false
        while (blks.tail.nonEmpty && searching) {
          if (blks.tail.head <= limit) {
            if (block <= (blks.tail.head - blks.head)) {
              results = results :+ true
              registered = true
              searching = false
            }
          } else {
            if (block <= (limit - blks.head))
              results = results :+ true
            else
              results = results :+ false

            registered = true
            searching = false
          }

          blks = blks.tail
        }

        if (! registered) {
          if (block <= (limit - blks.head))
            results = results :+ true
          else
            results = results :+ false
        }

      }
    }

    results
  }

  println(getResults(Array(Array(1,2), Array(2,3,3), Array(2,3,1), Array(2,2,2))))

}

