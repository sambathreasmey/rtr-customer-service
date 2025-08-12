package dev.sambathreasmey.customer.config;

import dev.sambathreasmey.customer.client.JsonPlaceholderClient;
import dev.sambathreasmey.customer.client.PlatziFakeStoreClient;
import dev.sambathreasmey.customer.util.HttpInterfaceWebClient;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class HttpInterfaceWebClientConfig {

    private final HttpInterfaceWebClient httpInterfaceWebClient;

    @Bean
    public PlatziFakeStoreClient platziFakeStoreClient() {
        return httpInterfaceWebClient
                .createClient(
                        "https://api.escuelajs.co/api/v1",
                        PlatziFakeStoreClient.class
                );
    }

    @Bean
    public JsonPlaceholderClient jsonPlaceholderClient() {
        return httpInterfaceWebClient
                .createClient(
                        "https://jsonplaceholder.typicode.com",
                        JsonPlaceholderClient.class
                );
    }

}
