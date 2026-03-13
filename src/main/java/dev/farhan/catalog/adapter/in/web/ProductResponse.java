package dev.farhan.catalog.adapter.in.web;

import java.math.BigDecimal;

public record ProductResponse(String id, String name, String description, BigDecimal price, int stockQuantity) {
}
