package org.hayk.leetcode.medium

/**
 * Number: 146
 * Name: LRU Cache
 * URL: https://leetcode.com/problems/lru-cache
 */
object Number146 {

  // Cache with Integer keys/values expected by leetcode
  class LRUCache(_capacity: Int)
    extends GenericLRUCache[Int, Int](_capacity) {

    def get(key: Int): Int = super.getOption(key).fold(-1)(identity)
  }

  case class KeyNode[K](key: K, var prev: KeyNode[K] = null, var next: KeyNode[K] = null)
  case class ValueNode[K, V](value: V, keyNode: KeyNode[K])

  // Needs review/fix
  class GenericLRUCache[A, B](_capacity: Int) {

    private var cache = Map[A, ValueNode[A, B]]()

    // DoubleLinkedList
    private var firstKey: KeyNode[A] = null
    private var lastKey: KeyNode[A] = null

    def getOption(key: A): Option[B] =
      cache.get(key)
        .map { valueNode =>
          moveKeyToEnd(valueNode.keyNode)
          valueNode.value
        }

    def put(key: A, value: B): Unit = {
      val valueNode = cache.getOrElse(key, null)

      // key exists - update the value
      if (valueNode != null) {
        val keyNode = valueNode.keyNode
        moveKeyToEnd(keyNode)
        cache += (key -> ValueNode(value, keyNode))
        return
      }

      // new key - add to the cache
      if (cache.size == _capacity) {
        cache -= firstKey.key
        firstKey = firstKey.next
        if (firstKey != null)
          firstKey.prev = null
      }

      val keyNode = KeyNode(key)

      if (cache.isEmpty) {
        firstKey = keyNode
        lastKey = keyNode
      } else {
        lastKey.next = keyNode
        keyNode.prev = lastKey
        lastKey = keyNode
      }

      cache += (key -> ValueNode(value, lastKey))
    }

    private def moveKeyToEnd(keyNode: KeyNode[A]): Unit =
      if (keyNode.prev != null) {
        if (keyNode.next != null) {
          keyNode.prev.next = keyNode.next
          keyNode.next.prev = keyNode.prev
          lastKey.next = keyNode
          keyNode.prev = lastKey
          keyNode.next = null
          lastKey = keyNode
        } else {
          // keyNode is the firstKey
          if (keyNode.next != null) {
            val temp = firstKey
            firstKey = firstKey.next
            firstKey.prev = null
            lastKey.next = temp
            temp.prev = lastKey
            temp.next = null
            lastKey = temp
          }
        }
      }
  }

}
