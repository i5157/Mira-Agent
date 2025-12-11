package com.ibrahim.miraagent.infrstructure.config;

import com.ibrahim.miraagent.domain.entity.LLMModel;
import com.ibrahim.miraagent.domain.repository.LLMModelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DataInitializer implements ApplicationRunner {

    @Autowired
    private LLMModelRepository llmModelRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        if (llmModelRepository.findAll().isEmpty()) {
            initializeModels();
        }
    }

    private void initializeModels() {

        llmModelRepository.save(new LLMModel("GPT-4", "OpenAI GPT-4 model",
                new BigDecimal("2.50"), 0.08, 100, "llm"));

        llmModelRepository.save(new LLMModel("Claude", "Anthropic Claude model",
                new BigDecimal("3.00"), 0.08, 50, "llm"));

        llmModelRepository.save(new LLMModel("LangChain", "LangChain framework",
                new BigDecimal("4.50"), 0.08, 30, "framework"));

        llmModelRepository.save(new LLMModel("RAG Pipeline", "Retrieval Augmented Generation pipeline",
                new BigDecimal("5.99"), 0.08, 25, "rag"));

        llmModelRepository.save(new LLMModel("CV Model", "Computer Vision model",
                new BigDecimal("19.99"), 0.15, 20, "cv"));

        llmModelRepository.save(new LLMModel("MongoDB", "MongoDB database",
                new BigDecimal("49.99"), 0.15, 15, "database"));

        llmModelRepository.save(new LLMModel("Vector DB", "Vector database for embeddings",
                new BigDecimal("89.99"), 0.15, 12, "database"));

        llmModelRepository.save(new LLMModel("Agent Framework", "AI Agent framework",
                new BigDecimal("39.99"), 0.15, 8, "agent"));

        llmModelRepository.save(new LLMModel("Embedding Model", "Text embedding model",
                new BigDecimal("79.99"), 0.20, 10, "llm"));

        llmModelRepository.save(new LLMModel("DEAF System", "DEAF architecture system",
                new BigDecimal("15.99"), 0.20, 25, "system"));

        llmModelRepository.save(new LLMModel("GPT-3.5", "OpenAI GPT-3.5 model",
                new BigDecimal("45.00"), 0.08, 5, "llm"));

        llmModelRepository.save(new LLMModel("LLaMA", "Meta LLaMA model",
                new BigDecimal("50.00"), 0.08, 7, "llm"));

        System.out.println("Sample LLM models initialized!");
    }
}

