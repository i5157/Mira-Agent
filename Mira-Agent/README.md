# MIRA-Agent

MIRA Agent application built with Spring Boot.

### LLM Model Endpoints:

- Get all models:                       GET     /api/models
- Get model by ID:                      GET     /api/models/{id}
- Search models:                        GET     /api/models/search?query={keyword}
- Get models by category:               GET     /api/models/category/{category}
- Get available models:                 GET     /api/models/available

### Agent Endpoints:

- Create new agent:                     POST    /api/agent
- Get agent:                            GET     /api/agent/{agentId}
- Add model to agent:                   POST    /api/agent/{agentId}/documents?modelId={modelId}&quantity={quantity}
- Remove model from agent:              DELETE  /api/agent/{agentId}/documents/{modelId}
- Empty agent:                          DELETE  /api/agent/{agentId}
- Complete agent:                       POST    /api/agent/{agentId}/complete

The MIRA Agent app supports following model categories:

    - llm
    - framework
    - rag
    - cv
    - database
    - agent
    - system
-----------------------------------------------------------------
    -- To work with the agent
    -1 first create an agent through "create new agent" endpoint.
    -2 Then you can add models,
    -3 view agent contents, 
    -4 and complete the agent.

### database configuration info
spring.datasource.url=jdbc:postgresql://localhost:5432/MIRAAgentDB
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
