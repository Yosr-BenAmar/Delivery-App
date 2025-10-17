package org.openapitools.services;

import org.openapitools.model.entity.Restaurant;
import org.openapitools.model.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {
    private final RestaurantRepository repository;

    public RestaurantService(RestaurantRepository repository) {
        this.repository = repository;
    }

    public List<Restaurant> getAllRestaurants() {
        return repository.findAll();
    }

    public Restaurant getRestaurantById(int id) {
        return repository.findById(id);
    }

    public Restaurant addRestaurant(Restaurant restaurant) {
        repository.save(restaurant);
        return restaurant;
    }

    public Restaurant updateRestaurant(int id, Restaurant updatedRestaurant) {
        Restaurant existing = repository.findById(id);
        if (existing != null) {
            repository.deleteById(id); // ou ajouter une méthode update dans repository
            repository.save(updatedRestaurant);
            return updatedRestaurant;
        }
        return null;
    }

    public boolean deleteRestaurant(int id) {
        Restaurant existing = repository.findById(id);
        if (existing != null) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
