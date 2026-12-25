# Spring AI
This repository is a playground for learning and experimenting new ideas with AI/LLMs using Spring AI

### Github Actions Build status
[![Build Status](https://github.com/harishkannarao/spring-ai/workflows/CI-main/badge.svg)](https://github.com/harishkannarao/spring-ai/actions?query=workflow%3ACI-main)

### Required Software and Tools
* Java Version: 25 (Execute **_java -version_** in command line after installation)
* Ollama: latest (Execute **ollama -v** in command line after installation)
* Docker: latest (Execute **docker --version** in command line after installation)
* Docker Compose: latest (Execute **docker compose version** in command line after installation)
* Integrated Development Environment: Any version IntelliJ Idea or Eclipse

### Serve and Run Ollama

On Mac/Linux as native app [run_ollama_on_mac.md](https://github.com/harishkannarao/spring-ai/blob/main/run_ollama_on_mac.md)

Using docker [run_ollama_with_docker.md](https://github.com/harishkannarao/spring-ai/blob/main/run_ollama_with_docker.md)

### Start docker dependencies

Pull the dependencies

    docker compose -f compose.yml pull

Start the dependencies

    docker compose -f compose.yml up --build -d

Stop the dependencies

    docker compose -f compose.yml down -v

Restart dependencies

    docker compose -f compose.yml down -v && docker compose -f compose.yml up --build -d

### Pull Ollama Models

    ollama pull gemma-4-26B-A4B-it-ultra-uncensored-heretic.i1-Q6_K.gguf

    ollama pull qwen3-embedding:0.6b

    ollama pull gemma4:e4b

### Build command

    ./mvnw clean install

### Run the application with maven

    ./mvnw clean spring-boot:run

### Run the application with maven local configuration against ollama

    ./mvnw clean test-compile exec:java@run-local

### Run the application with maven local configuration against AWS AI

    export AWS_AI_ACCESS_KEY_ID={aws_key_id}

    export AWS_AI_SECRET_ACCESS_KEY={aws_secret_key}

    ./mvnw clean test-compile exec:java@run-local-aws

### Run the application with maven local configuration against Open AI

    export OPEN_AI_KEY={open_ai_key}

    ./mvnw clean test-compile exec:java@run-local-openai

### Run the application with maven local configuration against private vLLM

    ./mvnw clean test-compile exec:java@run-private-vllm

### Run application with java

    ./mvnw clean install -Dmaven.test.skip=true

    java -jar target/spring-ai-0.0.1-SNAPSHOT.jar

### Debug or Run integration test using Maven or IDE pointing to AWS Bedrock

Set the following environment variables to debug or run tests from IDE pointing to AWS

    export AI_BEDROCK_CHAT_ENABLED=true
    export AI_BEDROCK_EMBEDDING_ENABLED=true
    export APP_AI_CHAT_PROVIDER=aws
    export APP_AI_EMBEDDING_PROVIDER=aws
    export AWS_AI_ACCESS_KEY_ID={aws_key_id}
    export AWS_AI_SECRET_ACCESS_KEY={aws_secret_key}

    ./mvnw clean install