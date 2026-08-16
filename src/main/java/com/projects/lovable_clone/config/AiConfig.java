package com.projects.lovable_clone.config;

import com.openai.core.Timeout;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.openai.http.okhttp.OpenAiHttpClientBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class AiConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder){
        return builder
                .defaultAdvisors(
                        new SimpleLoggerAdvisor()
                )
                .build();
    }

    @Bean
    public OpenAiHttpClientBuilderCustomizer openAiHttpClientBuilderCustomizer() {
        return builder -> {
            Timeout customTimeout = Timeout.builder()
                    .read(Duration.ofMinutes(10))
                    .connect(Duration.ofSeconds(120))
                    .write(Duration.ofMinutes(5))
                    .build();

            builder.timeout(customTimeout);
        };
    }
}

