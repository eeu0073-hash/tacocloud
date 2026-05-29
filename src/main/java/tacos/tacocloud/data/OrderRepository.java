package tacos.tacocloud.data;

import org.springframework.data.mongodb.repository.MongoRepository;

import tacos.tacocloud.TacoOrder;

public interface OrderRepository
        extends MongoRepository<TacoOrder, String> {

}