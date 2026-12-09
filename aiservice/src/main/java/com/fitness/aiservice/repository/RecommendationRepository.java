package com.fitness.aiservice.repository;

import com.fitness.aiservice.config.MongoConfig;
import com.fitness.aiservice.model.recommendation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecommendationRepository extends MongoRepository<recommendation, String> {
    List<recommendation> findByUserId(String userId);
    Optional<recommendation> findByActivityId(String activityId);
}
