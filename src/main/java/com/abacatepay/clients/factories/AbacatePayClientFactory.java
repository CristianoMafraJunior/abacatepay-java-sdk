package com.abacatepay.clients.factories;

import com.abacatepay.clients.AbacatePayClient;
import com.abacatepay.clients.exceptions.handlers.CustomExceptionDecoder;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import feign.Feign;
import feign.RequestInterceptor;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;

public class AbacatePayClientFactory {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    static {
        MAPPER.registerModule(new JavaTimeModule());
    }

    public static AbacatePayClient create(
            String baseUrl, RequestInterceptor requestInterceptor
    ) {
        return createClient(AbacatePayClient.class, baseUrl, requestInterceptor);
    }

    /**
     * Cria um cliente Feign tipado para a API informada (v1, v2, etc.).
     */
    public static <T> T createClient(
            Class<T> apiType,
            String baseUrl,
            RequestInterceptor requestInterceptor
    ) {
        return Feign.builder()
                .decoder(new JacksonDecoder(MAPPER))
                .encoder(new JacksonEncoder(MAPPER))
                .errorDecoder(new CustomExceptionDecoder())
                .requestInterceptor(requestInterceptor)
                .target(apiType, baseUrl);
    }
}
