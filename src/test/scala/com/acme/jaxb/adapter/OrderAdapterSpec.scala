package com.acme.jaxb.adapter

import com.acme.jaxb.generated.Order
import org.scalatest.funsuite.AnyFunSuite

class OrderAdapterSpec extends AnyFunSuite {
  test("toDto converts an order") {
    assert(OrderAdapter.toDto(Order("a", 10.0)) == OrderDto("a", 10.0))
  }

  test("toOrder converts a dto") {
    assert(OrderAdapter.toOrder(OrderDto("a", 10.0)) == Order("a", 10.0))
  }

  test("describe formats an order") {
    assert(OrderAdapter.describe(Order("a", 10.0)) == "Order a = 10.0")
  }

  test("isPaid detects a zero balance") {
    assert(OrderAdapter.isPaid(Order("a", 0.0)))
  }

  test("idOf returns the id") {
    assert(OrderAdapter.idOf(Order("a", 10.0)) == "a")
  }
}
