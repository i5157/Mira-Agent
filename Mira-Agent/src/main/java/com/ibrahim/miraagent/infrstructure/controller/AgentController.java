package com.ibrahim.miraagent.infrstructure.controller;

import com.ibrahim.miraagent.domain.entity.LLMAgent;
import com.ibrahim.miraagent.domain.entity.LLMModel;
import com.ibrahim.miraagent.domain.repository.AgentRepository;
import com.ibrahim.miraagent.domain.repository.LLMModelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/agent")
public class AgentController {

    @Autowired
    private AgentRepository agentRepository;

    @Autowired
    private LLMModelRepository llmModelRepository;

    @PostMapping
    public LLMAgent createAgent() {
        LLMAgent agent = new LLMAgent();
        return agentRepository.save(agent);
    }

    @GetMapping("/{agentId}")
    public ResponseEntity<LLMAgent> getAgent(@PathVariable Long agentId) {
        Optional<LLMAgent> agent = agentRepository.findById(agentId);
        if (agent.isPresent()) {
            return ResponseEntity.ok(agent.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{agentId}/documents")
    public ResponseEntity<LLMAgent> addModelToAgent(
            @PathVariable Long agentId,
            @RequestParam Long modelId,
            @RequestParam Integer quantity) {

        Optional<LLMAgent> agentOpt = agentRepository.findById(agentId);
        Optional<LLMModel> modelOpt = llmModelRepository.findById(modelId);

        if (agentOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        if (modelOpt.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        LLMAgent agent = agentOpt.get();
        LLMModel model = modelOpt.get();

        if (model.getStockQuantity() < quantity) {
            return ResponseEntity.badRequest().build();
        }

        agent.addDocument(model, quantity);

        model.reduceStock(quantity);
        llmModelRepository.save(model);

        LLMAgent savedAgent = agentRepository.save(agent);
        return ResponseEntity.ok(savedAgent);
    }

    @DeleteMapping("/{agentId}/documents/{modelId}")
    public ResponseEntity<LLMAgent> removeModelFromAgent(
            @PathVariable Long agentId,
            @PathVariable Long modelId) {

        Optional<LLMAgent> agentOpt = agentRepository.findById(agentId);
        Optional<LLMModel> modelOpt = llmModelRepository.findById(modelId);

        if (agentOpt.isEmpty() || modelOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        LLMAgent agent = agentOpt.get();
        LLMModel model = modelOpt.get();

        agent.removeDocument(model);
        LLMAgent savedAgent = agentRepository.save(agent);

        return ResponseEntity.ok(savedAgent);
    }

    @DeleteMapping("/{agentId}")
    public ResponseEntity<LLMAgent> emptyAgent(@PathVariable Long agentId) {
        Optional<LLMAgent> agentOpt = agentRepository.findById(agentId);

        if (agentOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        LLMAgent agent = agentOpt.get();
        agent.clearDocuments();
        LLMAgent savedAgent = agentRepository.save(agent);

        return ResponseEntity.ok(savedAgent);
    }

    @PostMapping("/{agentId}/complete")
    public ResponseEntity<String> completeAgent(@PathVariable Long agentId) {
        Optional<LLMAgent> agentOpt = agentRepository.findById(agentId);

        if (agentOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        LLMAgent agent = agentOpt.get();

        if (agent.isEmpty()) {
            return ResponseEntity.badRequest().body("Agent is empty");
        }

        agent.markAsCompleted();
        agentRepository.save(agent);

        return ResponseEntity.ok("Agent completed successfully. Total: $" + agent.getTotal());
    }
}

