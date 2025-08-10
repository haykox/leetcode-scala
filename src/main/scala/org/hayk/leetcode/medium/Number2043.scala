package org.hayk.leetcode.medium

/**
 * Number: 2043
 * Name: Simple Bank System
 * URL: https://leetcode.com/problems/simple-bank-system/
 */
object Number2043_Test extends App {

  val bank = new Bank(Array(10,100,20,50,30))
  val result_1 = bank.withdraw(3,10)
  val result_2 = bank.transfer(5,1,20)
  val result_3 = bank.deposit(5,20)
  val result_4 = bank.transfer(3,4,15)
  val result_5 = bank.withdraw(10,50)

  assert(
    List(result_1, result_2, result_3, result_4, result_5)
      == List(true, true, true, false, false)
  )
}

class Bank(_balance: Array[Long]) {
  private val numBalances = _balance.length

  def transfer(account1: Int, account2: Int, money: Long): Boolean = {
    if (account1 > numBalances || account2 > numBalances) return false;

    val acc1Index = account1 - 1
    val acc2Index = account2 - 1
    if (_balance(acc1Index) < money)
      false
    else {
      _balance(acc1Index) -= money
      _balance(acc2Index) += money
      true
    }
  }

  def deposit(account: Int, money: Long): Boolean = {
    if (account > numBalances) return false;

    val accIndex = account - 1
    _balance(accIndex) += money
    true
  }

  def withdraw(account: Int, money: Long): Boolean = {
    if (account > numBalances) return false;

    val accIndex = account - 1
    if (_balance(accIndex) < money)
      false
    else {
      _balance(accIndex) -= money
      true
    }
  }
}

