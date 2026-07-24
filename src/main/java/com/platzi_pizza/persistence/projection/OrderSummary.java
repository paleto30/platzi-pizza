package com.platzi_pizza.persistence.projection;

import java.time.LocalDateTime;
import java.util.UUID;

public interface OrderSummary {
    UUID getIdOrder();
    String customerName();
    LocalDateTime getOrderDate();
    Double getOrderTotal();
    String getPizzaNames();
}
