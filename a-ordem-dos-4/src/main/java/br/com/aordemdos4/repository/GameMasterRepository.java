package br.com.aordemdos4.repository;

import br.com.aordemdos4.model.GameMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface GameMasterRepository extends MongoRepository<GameMaster, String> {
    Optional<GameMaster> findByEmail(String email);
}