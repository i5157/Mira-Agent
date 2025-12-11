package com.ibrahim.miraagent.infrstructure.repository;

import com.ibrahim.miraagent.domain.entity.LLMModel;
import com.ibrahim.miraagent.domain.repository.LLMModelRepository;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class JpaLLMModelRepository implements LLMModelRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<LLMModel> findAll() {
        TypedQuery<LLMModel> query = entityManager.createQuery(
                "SELECT m FROM LLMModel m", LLMModel.class);
        return query.getResultList();
    }

    @Override
    public Optional<LLMModel> findById(Long id) {
        LLMModel model = entityManager.find(LLMModel.class, id);
        return Optional.ofNullable(model);
    }

    @Override
    public List<LLMModel> findByNameContainingIgnoreCase(String name) {
        TypedQuery<LLMModel> query = entityManager.createQuery(
                "SELECT m FROM LLMModel m WHERE LOWER(m.name) LIKE LOWER(:name)",
                LLMModel.class);
        query.setParameter("name", "%" + name + "%");
        return query.getResultList();
    }

    @Override
    public List<LLMModel> findByCategory(String category) {
        TypedQuery<LLMModel> query = entityManager.createQuery(
                "SELECT m FROM LLMModel m WHERE m.category = :category",
                LLMModel.class);
        query.setParameter("category", category);
        return query.getResultList();
    }

    @Override
    public LLMModel save(LLMModel llmModel) {
        if (llmModel.getId() == null) {
            entityManager.persist(llmModel);
            return llmModel;
        } else {
            return entityManager.merge(llmModel);
        }
    }

    @Override
    public void deleteById(Long id) {
        LLMModel model = entityManager.find(LLMModel.class, id);
        if (model != null) {
            entityManager.remove(model);
        }
    }

    @Override
    public List<LLMModel> findByStockQuantityGreaterThan(Integer quantity) {
        TypedQuery<LLMModel> query = entityManager.createQuery(
                "SELECT m FROM LLMModel m WHERE m.stockQuantity > :quantity",
                LLMModel.class);
        query.setParameter("quantity", quantity);
        return query.getResultList();
    }
}

