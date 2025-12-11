package com.ibrahim.miraagent.domain.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ibrahim_alzahrani_llm_agent")
public class LLMAgent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "llmAgent", cascade = CascadeType.ALL,
            orphanRemoval = true, fetch = FetchType.LAZY)
    private List<RAGDocument> documents = new ArrayList<>();

    @Column(name = "created_date", nullable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AgentStatus status;

    public LLMAgent() {
        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();
        this.status = AgentStatus.ACTIVE;
    }

    public Long getId() {
        return id;
    }

    public List<RAGDocument> getDocuments() {
        return documents;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public AgentStatus getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDocuments(List<RAGDocument> documents) {
        this.documents = documents;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }

    public void setStatus(AgentStatus status) {
        this.status = status;
    }

    public void addDocument(LLMModel llmModel, Integer quantity) {
        // Check if model already exists in agent
        RAGDocument existingDocument = findDocumentByModel(llmModel);

        if (existingDocument != null) {
            existingDocument.increaseQuantity(quantity);
        } else {
            RAGDocument newDocument = new RAGDocument(llmModel, quantity, this);
            documents.add(newDocument);
        }

        this.updatedDate = LocalDateTime.now();
    }

    public void removeDocument(LLMModel llmModel) {
        documents.removeIf(doc -> doc.getLlmModel().getId().equals(llmModel.getId()));
        this.updatedDate = LocalDateTime.now();
    }

    public void clearDocuments() {
        documents.clear();
        this.updatedDate = LocalDateTime.now();
    }

    public BigDecimal getSubtotal() {
        return documents.stream()
                .map(RAGDocument::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getTotalTax() {
        return documents.stream()
                .map(RAGDocument::getTaxAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getTotal() {
        return getSubtotal().add(getTotalTax());
    }

    public int getTotalItems() {
        return documents.stream()
                .mapToInt(RAGDocument::getQuantity)
                .sum();
    }

    public boolean isEmpty() {
        return documents.isEmpty();
    }

    public void markAsCompleted() {
        this.status = AgentStatus.COMPLETED;
        this.updatedDate = LocalDateTime.now();
    }

    private RAGDocument findDocumentByModel(LLMModel llmModel) {
        return documents.stream()
                .filter(doc -> doc.getLlmModel().getId().equals(llmModel.getId()))
                .findFirst()
                .orElse(null);
    }
}

