package com.ibrahim.miraagent.domain.repository;

import com.ibrahim.miraagent.domain.entity.LLMAgent;
import com.ibrahim.miraagent.domain.entity.AgentStatus;
import java.util.List;
import java.util.Optional;

public interface AgentRepository {
    LLMAgent save(LLMAgent llmAgent);
    Optional<LLMAgent> findById(Long id);
    List<LLMAgent> findAll();
    List<LLMAgent> findByStatus(AgentStatus status);
    void deleteById(Long id);
}

