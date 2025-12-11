package com.ibrahim.miraagent.infrstructure.controller;

import com.ibrahim.miraagent.domain.entity.LLMModel;
import com.ibrahim.miraagent.domain.repository.LLMModelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/models")
public class LLMModelController {

    @Autowired
    private LLMModelRepository llmModelRepository;


    @GetMapping
    public List<LLMModel> getAllModels() {
        return llmModelRepository.findAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<LLMModel> getModelById(@PathVariable Long id) {
        Optional<LLMModel> model = llmModelRepository.findById(id);
        if (model.isPresent()) {
            return ResponseEntity.ok(model.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping("/search")
    public List<LLMModel> searchModels(@RequestParam String query) {
        return llmModelRepository.findByNameContainingIgnoreCase(query);
    }


    @GetMapping("/category/{category}")
    public List<LLMModel> getModelsByCategory(@PathVariable String category) {
        return llmModelRepository.findByCategory(category);
    }


    @GetMapping("/available")
    public List<LLMModel> getAvailableModels() {
        return llmModelRepository.findByStockQuantityGreaterThan(0);
    }
}

