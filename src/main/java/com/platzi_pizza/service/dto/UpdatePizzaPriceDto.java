package com.platzi_pizza.service.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class UpdatePizzaPriceDto {
    private UUID idPizza;
    private Double price;
}

