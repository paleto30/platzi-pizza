package com.platzi_pizza.persistence.repository;

import com.platzi_pizza.persistence.entity.OrderEntity;
import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

public interface OrderRepository extends ListCrudRepository<OrderEntity, UUID> {
}
