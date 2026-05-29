package tacos.tacocloud.data;

import org.springframework.data.mongodb.repository.MongoRepository;

import tacos.tacocloud.User;

public interface UserRepository
        extends MongoRepository<User, String> {

    User findByUsername(String username);
}