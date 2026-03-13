package dev.farhan.catalog.adapter.in.web;

import java.math.BigDecimal;

public record CreateOrderResponse(String orderId, BigDecimal totalAmount, String createdAt) {
}
