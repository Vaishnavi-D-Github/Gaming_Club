package com.vaish.gamingclub.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.vaish.gamingclub.modal.Game;

@Repository
public interface GameRepository extends MongoRepository<Game, String> {
    
}
