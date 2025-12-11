package com.ibrahim.miraagent.domain.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "ibrahim_alzahrani_rag_document")
public class RAGDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "llm_model_id", nullable = false)
    private LLMModel llmModel;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;  // Price at time of adding to agent

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "llm_agent_id", nullable = false)
    private LLMAgent llmAgent;

    public RAGDocument() {}

    public RAGDocument(LLMModel llmModel, Integer quantity, LLMAgent llmAgent) {
        this.llmModel = llmModel;
        this.quantity = quantity;
        this.unitPrice = llmModel.getPrice(); // Capture current price
        this.llmAgent = llmAgent;
    }

    public Long getId() {
        return id;
    }

    public LLMModel getLlmModel() {
        return llmModel;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public LLMAgent getLlmAgent() {
        return llmAgent;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setLlmModel(LLMModel llmModel) {
        this.llmModel = llmModel;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setLlmAgent(LLMAgent llmAgent) {
        this.llmAgent = llmAgent;
    }

    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public BigDecimal getTaxAmount() {
        return getSubtotal().multiply(BigDecimal.valueOf(llmModel.getTaxRate()));
    }

    public BigDecimal getTotalWithTax() {
        return getSubtotal().add(getTaxAmount());
    }

    public void increaseQuantity(int amount) {
        this.quantity += amount;
    }

    public void decreaseQuantity(int amount) {
        if (this.quantity > amount) {
            this.quantity -= amount;
        } else {
            this.quantity = 0;
        }
    }
}

