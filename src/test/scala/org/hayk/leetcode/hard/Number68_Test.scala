package org.hayk.leetcode.hard

import org.hayk.leetcode.hard.Number68.justify
import org.scalatest.flatspec.AnyFlatSpec

class Number68_Test extends AnyFlatSpec {

  "Text Justifier" should "handle lines with multiple words" in {
    assert(
      justify(
        Array("This", "is", "an", "example", "of", "text", "justification."), 16)
          == List("This    is    an", "example  of text", "justification.  ")
    )
  }

  it should "handle lines with single word" in {
    assert(
      justify(
        Array("What", "must", "be", "acknowledgment", "shall", "be"), 16)
          == List("What   must   be", "acknowledgment  ", "shall be        ")
    )
  }

  it should "handle the last line" in {
    assert(
      justify(
        Array("Science", "is", "what", "we", "understand", "well", "enough", "to",
          "explain", "to", "a", "computer.", "Art", "is", "everything", "else", "we", "do"), 20)
            == List("Science  is  what we", "understand      well", "enough to explain to",
              "a  computer.  Art is", "everything  else  we", "do                  ")
    )
  }
}
