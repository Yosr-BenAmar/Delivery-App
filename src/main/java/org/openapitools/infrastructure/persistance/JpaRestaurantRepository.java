package org.openapitools.infrastructure.persistance;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.openapitools.model.entity.Restaurant;
import org.openapitools.model.repository.RestaurantRepository;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Repository
public class JpaRestaurantRepository implements RestaurantRepository {
    private List<Restaurant> restaurants = new ArrayList<>();

    public JpaRestaurantRepository() {
        loadFromJson();
    }

    private void loadFromJson() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream inputStream = getClass().getResourceAsStream("/bd/restaurants.json");
            if (inputStream != null) {
                restaurants = mapper.readValue(inputStream, new TypeReference<List<Restaurant>>() {});
            } else {
                System.err.println("⚠️ Fichier restaurants.json non trouvé !");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Restaurant> findAll() {
        return restaurants;
    }

    @Override
    public Restaurant findById(int id) {
        return restaurants.stream()
                .filter(r -> r.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void save(Restaurant restaurant) {
        restaurants.add(restaurant);
    }

    @Override
    public void deleteById(int id) {
        restaurants.removeIf(r -> r.getId() == id);
    }
}
