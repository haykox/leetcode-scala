package org.hayk.leetcode.medium

/**
 * Number: 2271
 * Name: Maximum White Tiles Covered by a Carpet
 * URL: https://leetcode.com/problems/maximum-white-tiles-covered-by-a-carpet/
 */
// Memory Limit Exceeded
// 33 / 51 testcases passed
object Number2271 extends App {

  def maximumWhiteTiles(tiles: Array[Array[Int]], carpetLen: Int): Int = {

    val sortedTiles = tiles.sortBy(_(0))
    var maxTileCount = 0
    var returnMax = false

    var i = 0
    while (i < sortedTiles.length && !returnMax) {
      var j = i
      var totalTileCount = 0
      var keepCovering = true
      val carpetEnd = sortedTiles(i)(0) + carpetLen - 1
      while (j < sortedTiles.length && keepCovering && !returnMax) {
        val curRange = sortedTiles(j)

        if (curRange(0) <= carpetEnd) {
          val maxIndex = Math.min(curRange(1), carpetEnd)
          val tileCount = maxIndex - curRange(0) + 1
          totalTileCount += tileCount
          if (totalTileCount >= carpetLen) {
            returnMax = true
          }
        } else {
          keepCovering = false
          if (totalTileCount > maxTileCount)
            maxTileCount = totalTileCount
        }
        j += 1
      }
      if (totalTileCount > maxTileCount) {
        maxTileCount = totalTileCount
        println(s"maxTileCount: $maxTileCount")
      }

      i += 1
    }

    if (returnMax)
      carpetLen
    else
      maxTileCount
  }

  println(
    maximumWhiteTiles(
      Array(Array(8051,8057), Array(8074,8089), Array(7994,7995), Array(7969,7987), Array(8013,8020), Array(8123,8139), Array(7930,7950), Array(8096,8104), Array(7917,7925), Array(8027,8035), Array(8003,8011)),
      9854
    ))

//    println(
//      maximumWhiteTiles(
//        Array(Array(1,5), Array(10,11), Array(12,18), Array(20,25), Array(30,32)),
//        10
//      ))

}
