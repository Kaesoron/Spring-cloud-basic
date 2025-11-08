package org.kaesoron.filters;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.stereotype.Component;

@Component
public class CustomTokenRelayGatewayFilterFactory
        extends AbstractGatewayFilterFactory<CustomTokenRelayGatewayFilterFactory.Config> {

    public CustomTokenRelayGatewayFilterFactory() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            // Здесь вы могли бы добавить audience в токен
            System.out.println("CustomTokenRelay applied! Audience: " + config.getAudience());
            return chain.filter(exchange);
        };
    }

    public static class Config {
        private String audience;

        public String getAudience() {
            return audience;
        }

        public void setAudience(String audience) {
            this.audience = audience;
        }
    }
}

