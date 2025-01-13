package org.hayk.leetcode.medium

import org.hayk.leetcode.medium.Number1390._
import org.scalatest.flatspec.AnyFlatSpec

class Number1390_Test extends AnyFlatSpec {

  "Divisors Addition" should "handle typical numbers" in {
    assert(
      sumFourDivisors(Array(21, 4, 7))
        == 32
    )
  }

  it should "handle duplicates" in {
    assert(
      sumFourDivisors(Array(21, 21))
        == 64
    )
  }

  it should "handle zeros" in {
    assert(
      sumFourDivisors(Array(1, 2, 3, 4, 5))
        == 0
    )
  }
}
