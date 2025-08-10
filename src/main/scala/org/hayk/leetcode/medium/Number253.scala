package org.hayk.leetcode.medium

import scala.collection.mutable

/**
 * Number: 253
 * Name: Meeting Rooms II
 * URL: https://leetcode.com/problems/meeting-rooms-ii/
 */
object Number253 extends App {

  def minMeetingRooms(intervals: Array[Array[Int]]): Int = {

    val sorted = intervals.
      sortWith((int1, int2) =>
        if (int1(0) < int2(0)) true
        else false)

    val rooms = mutable.PriorityQueue()(Ordering.Int.reverse)

    for (meeting <- sorted) {
      if (rooms.nonEmpty && meeting(0) >= rooms.head) {
        rooms.dequeue()
      }

      rooms.enqueue(meeting(1))
    }

    rooms.length
  }

}
