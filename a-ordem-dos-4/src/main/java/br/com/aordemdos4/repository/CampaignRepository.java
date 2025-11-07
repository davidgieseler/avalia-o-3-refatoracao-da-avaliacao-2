package br.com.aordemdos4.repository;

import br.com.aordemdos4.model.Campaign;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CampaignRepository extends MongoRepository<Campaign, String> {
    Optional<Campaign> findByCode(String code);
    List<Campaign> findByGameMasterId(String gameMasterId);
}