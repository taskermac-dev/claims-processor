package com.acme.core

import org.scalatest.funsuite.AnyFunSuite

class PricingSpec extends AnyFunSuite {
  test("tax") {
    assert(Pricing.tax(100.0) == 20.0)
  }

  test("total") {
    assert(Pricing.total(100.0) == 120.0)
  }

  test("isFree") {
    assert(Pricing.isFree(0.0))
  }

  test("label") {
    assert(Pricing.label(5.0) == "price=$5.0")
  }

  test("discounted above threshold") {
    assert(Pricing.discounted(150.0) == 140.0)
  }

  test("discounted below threshold") {
    assert(Pricing.discounted(50.0) == 50.0)
  }

  test("isExpensive") {
    assert(Pricing.isExpensive(150.0))
  }

  test("applyDiscount") {
    assert(Pricing.applyDiscount(50.0, 10.0) == 40.0)
  }
}
