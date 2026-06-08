package com.platzi_pizza.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "order_item")
@IdClass(OrderItemId.class)
@NoArgsConstructor
@Getter
@Setter
public class OrderItemEntity {

    @Id
    @Column(name = "id_order", nullable = false)
    private UUID idOrder;

    @Id
    @Column(name = "id_item", nullable = false)
    private UUID idItem;


    @Column(name = "id_pizza", nullable = false)
    private UUID idPizza;

    @Column(nullable = false, columnDefinition = "Decimal(2,1)")
    private Double quantity;

    @Column(nullable = false, columnDefinition = "Decimal(5,2)")
    private Double price;

    @OneToOne
    @JoinColumn(
            name = "id_pizza",
            referencedColumnName = "id_pizza",
            insertable = false,
            updatable = false
    )
    private PizzaEntity pizza;

    @ManyToOne
    @JoinColumn(
            name = "id_order",
            referencedColumnName = "id_order",
            insertable = false,
            updatable = false
    )
    @JsonIgnore
    private OrderEntity order;
}
