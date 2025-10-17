package org.openapitools.model.repository;

import org.openapitools.model.entity.Restaurant;

import java.util.List;
public interface RestaurantRepository {

    List<Restaurant> findAll();
    Restaurant findById(int id);
    void save(Restaurant restaurant);
    void deleteById(int id);
}
