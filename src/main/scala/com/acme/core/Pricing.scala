package com.acme.core

object Pricing {
  def tax(price: Double): Double = price * 0.2

  def total(price: Double): Double = price + tax(price)

  def isFree(price: Double): Boolean = price == 0.0

  def label(price: Double): String = s"price=$$$price"

  def discounted(price: Double): Double = {
    if (price > 100.0) {
      price - 10.0
    } else {
      price
    }
  }

  def isExpensive(price: Double): Boolean = price > 100.0

  def applyDiscount(price: Double, off: Double): Double = price - off

  // round is intentionally untested.
  def round(price: Double): Double = math.round(price).toDouble
}
