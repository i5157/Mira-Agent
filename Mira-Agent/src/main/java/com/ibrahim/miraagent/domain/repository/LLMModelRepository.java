package com.ibrahim.miraagent.domain.repository;

import com.ibrahim.miraagent.domain.entity.LLMModel;
import java.util.List;
import java.util.Optional;

public interface LLMModelRepository {
    List<LLMModel> findAll();
    Optional<LLMModel> findById(Long id);
    List<LLMModel> findByNameContainingIgnoreCase(String name);
    List<LLMModel> findByCategory(String category);
    LLMModel save(LLMModel llmModel);
    void deleteById(Long id);
    List<LLMModel> findByStockQuantityGreaterThan(Integer quantity);
}

