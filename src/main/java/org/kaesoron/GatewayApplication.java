package org.kaesoron;

import org.kaesoron.filters.CustomTokenRelayGatewayFilterFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GatewayApplication implements CommandLineRunner {

    private final CustomTokenRelayGatewayFilterFactory filterFactory;

    public GatewayApplication(CustomTokenRelayGatewayFilterFactory filterFactory) {
        this.filterFactory = filterFactory;
    }

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Хардкод проверка
        CustomTokenRelayGatewayFilterFactory.Config config = new CustomTokenRelayGatewayFilterFactory.Config();
        config.setAudience("my-custom-audience");

        // Имитация вызова фильтра
        filterFactory.apply(config).filter(null, exchange -> {
            System.out.println("Filter chain executed.");
            return null; // просто для примера
        });

        System.out.println("CustomTokenRelay test finished!");
    }
}