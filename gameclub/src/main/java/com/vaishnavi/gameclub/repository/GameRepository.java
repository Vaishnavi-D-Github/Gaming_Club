package com.vaishnavi.gameclub.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.vaishnavi.gameclub.modal.Game;

@Repository
public interface GameRepository extends MongoRepository<Game, String> {

    
} 
