package com.ibrahim.miraagent.infrstructure.repository;

import com.ibrahim.miraagent.domain.entity.LLMAgent;
import com.ibrahim.miraagent.domain.entity.AgentStatus;
import com.ibrahim.miraagent.domain.repository.AgentRepository;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class JpaAgentRepository implements AgentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public LLMAgent save(LLMAgent llmAgent) {
        if (llmAgent.getId() == null) {
            entityManager.persist(llmAgent);
            return llmAgent;
        } else {
            return entityManager.merge(llmAgent);
        }
    }

    @Override
    public Optional<LLMAgent> findById(Long id) {

        TypedQuery<LLMAgent> query = entityManager.createQuery(
                "SELECT ag FROM LLMAgent ag " +
                        "LEFT JOIN FETCH ag.documents doc " +
                        "LEFT JOIN FETCH doc.llmModel " +
                        "WHERE ag.id = :id",
                LLMAgent.class);
        query.setParameter("id", id);

        try {
            LLMAgent agent = query.getSingleResult();
            return Optional.of(agent);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<LLMAgent> findAll() {
        TypedQuery<LLMAgent> query = entityManager.createQuery(
                "SELECT ag FROM LLMAgent ag", LLMAgent.class);
        return query.getResultList();
    }

    @Override
    public List<LLMAgent> findByStatus(AgentStatus status) {
        TypedQuery<LLMAgent> query = entityManager.createQuery(
                "SELECT ag FROM LLMAgent ag WHERE ag.status = :status",
                LLMAgent.class);
        query.setParameter("status", status);
        return query.getResultList();
    }

    @Override
    public void deleteById(Long id) {
        LLMAgent agent = entityManager.find(LLMAgent.class, id);
        if (agent != null) {
            entityManager.remove(agent);
        }
    }
}

