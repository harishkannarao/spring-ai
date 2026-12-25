package com.harishkannarao.spring.spring_ai.config;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.OllamaEmbeddingModel;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.ai.ollama.api.OllamaEmbeddingOptions;
import org.springframework.ai.ollama.api.ThinkOption;
import org.springframework.ai.ollama.management.ModelManagementOptions;
import org.springframework.ai.ollama.management.PullModelStrategy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.time.Duration;

@Configuration
public class OllamaConfiguration {

	@Bean
	@ConditionalOnProperty(name = "app.ai.chat.provider", havingValue = "ollama")
	@Primary
	public ChatModel defaultChatModel(
		OllamaApi ollamaApi,
		@Value("${app.ai.chat.model}") String ollamaChatModel
	) {
		return OllamaChatModel.builder()
			.ollamaApi(ollamaApi)
			.modelManagementOptions(
				ModelManagementOptions.builder()
					.pullModelStrategy(PullModelStrategy.WHEN_MISSING)
					.timeout(Duration.ofMinutes(5))
					.build())
			.options(
				OllamaChatOptions.builder()
					.model(ollamaChatModel)
					.temperature(0.9)
					.thinkOption(new ThinkOption.ThinkBoolean(false))
// runs this model forever. default is 5 minutes
//					.keepAlive("-1m")
					.build()
			)
			.build();
	}

	@Bean
	@ConditionalOnProperty(name = "app.ai.translator.provider", havingValue = "ollama")
	@Qualifier("translatorModel")
	public ChatModel defaultTranslatorModel(
		OllamaApi ollamaApi,
		@Value("${app.ai.translator.model}") String ollamaTranslatorModel
	) {
		return OllamaChatModel.builder()
			.ollamaApi(ollamaApi)
			.modelManagementOptions(
				ModelManagementOptions.builder()
					.pullModelStrategy(PullModelStrategy.WHEN_MISSING)
					.timeout(Duration.ofMinutes(5))
					.build())
			.options(
				OllamaChatOptions.builder()
					.model(ollamaTranslatorModel)
					.temperature(0.9)
// runs this model forever. default is 5 minutes
//					.keepAlive("-1m")
					.build()
			)
			.build();
	}

	@Bean
	@ConditionalOnProperty(name = "app.ai.image-extraction.provider", havingValue = "ollama")
	@Qualifier("imageExtractionModel")
	public ChatModel defaultImageExtractionModel(
		OllamaApi ollamaApi,
		@Value("${app.ai.image-extraction.model}") String ollamaImageExtractionModel
	) {
		return OllamaChatModel.builder()
			.ollamaApi(ollamaApi)
			.modelManagementOptions(
				ModelManagementOptions.builder()
					.pullModelStrategy(PullModelStrategy.WHEN_MISSING)
					.timeout(Duration.ofMinutes(5))
					.build())
			.options(
				OllamaChatOptions.builder()
					.model(ollamaImageExtractionModel)
					.temperature(0.9)
// runs this model forever. default is 5 minutes
//					.keepAlive("-1m")
					.build()
			)
			.build();
	}

	@Bean
	@ConditionalOnProperty(name = "app.ai.embedding.provider", havingValue = "ollama")
	@Primary
	public EmbeddingModel defaultEmbeddingModel(
		OllamaApi ollamaApi,
		@Value("${app.ai.embedding.model}") String ollamaEmbeddingModel
	) {
		return OllamaEmbeddingModel.builder()
			.ollamaApi(ollamaApi)
			.modelManagementOptions(
				ModelManagementOptions.builder()
					.pullModelStrategy(PullModelStrategy.WHEN_MISSING)
					.timeout(Duration.ofMinutes(5))
					.build())
			.options(
				OllamaEmbeddingOptions.builder()
					.model(ollamaEmbeddingModel)
// runs this model forever. default is 5 minutes
//					.keepAlive("-1m")
					.build()
			)
			.build();
	}
}
