package org.kaesoron.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.reactive.function.client.ServerOAuth2AuthorizedClientExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class CustomTokenRelayConfiguration {

    @Autowired
    private WebClient.Builder webClientBuilder; // Spring Boot auto-configured

    @Bean
    public WebClient webClient() {
        // Просто строим WebClient через Builder
        return webClientBuilder.build();
    }
}
