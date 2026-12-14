package com.acme.jaxb.adapter

import com.acme.jaxb.generated.Order

object OrderAdapter {
  def toDto(order: Order): OrderDto = {
    OrderDto(order.id, order.total)
  }

  def toOrder(dto: OrderDto): Order = {
    Order(dto.id, dto.total)
  }

  def describe(order: Order): String = {
    s"Order ${order.id} = ${order.total}"
  }

  def isPaid(order: Order): Boolean = {
    order.total <= 0.0
  }

  def idOf(order: Order): String = {
    order.id
  }

  // format is intentionally untested.
  def format(order: Order): String = {
    val tag = s"id=${order.id}"
    val amount = s"total=${order.total}"
    s"[$tag $amount]"
  }

  // validate is intentionally untested.
  def validate(dto: OrderDto): Boolean = {
    dto.id != null && dto.total >= 0.0
  }

  // refund is intentionally untested.
  def refund(order: Order): Double = {
    order.total * -1.0
  }
}

case class OrderDto(id: String, total: Double)
