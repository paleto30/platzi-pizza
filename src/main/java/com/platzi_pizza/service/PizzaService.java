package com.platzi_pizza.service;

import com.platzi_pizza.persistence.entity.PizzaEntity;
import com.platzi_pizza.persistence.repository.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PizzaService {

    private final PizzaRepository pizzaRepository;

    @Autowired
    public PizzaService(PizzaRepository pizzaRepository) {
        this.pizzaRepository = pizzaRepository;
    }

    public List<PizzaEntity> getAll(){
        return this.pizzaRepository.findAll();
    }

    public List<PizzaEntity> getAvailable() {
        System.out.println(this.pizzaRepository.countByVeganTrue());
        return  this.pizzaRepository.findAllByAvailableTrueOrderByPrice();
    }

    public PizzaEntity getByName(String name) {
        return this.pizzaRepository.findAllByAvailableTrueAndNameIgnoreCase(name);
    }

    public List<PizzaEntity> getWhit(String ingredient){
        return this.pizzaRepository.findAllByAvailableTrueAndDescriptionContainingIgnoreCase(ingredient);
    }

    public List<PizzaEntity> getWithOut(String ingredient){
        return this.pizzaRepository.findAllByAvailableTrueAndDescriptionNotContainingIgnoreCase(ingredient);

    }

    public PizzaEntity getOneById(UUID idPizza){
        return  this.pizzaRepository.findById(idPizza).orElse(null);
    }

    public PizzaEntity create(PizzaEntity pizza){
        return  this.pizzaRepository.save(pizza);
    }

    public boolean exist(UUID idPizza){
        return this.pizzaRepository.existsById(idPizza);
    }

    public void delete(UUID idPizza) {
        this.pizzaRepository.deleteById(idPizza);
    }

}
