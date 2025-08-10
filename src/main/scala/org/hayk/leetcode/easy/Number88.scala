package org.hayk.leetcode.easy

/**
 * Number: 88
 * Name: Merge Sorted Array
 * URL: https://leetcode.com/problems/merge-sorted-array/
 */
object Number88 {
  def merge(nums1: Array[Int], m: Int, nums2: Array[Int], n: Int): Unit = {
    val nums = (nums1.slice(0, m) ++ nums2).sorted

    for (i <- nums1.indices)
      nums1(i) = nums(i)
  }
}

