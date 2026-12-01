package com.example.springEcom.model.dto;

import java.math.BigDecimal;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}
