package tacos.tacocloud.data;

import org.springframework.data.mongodb.repository.MongoRepository;

import tacos.tacocloud.Ingredient;

public interface IngredientRepository
        extends MongoRepository<Ingredient, String> {

}