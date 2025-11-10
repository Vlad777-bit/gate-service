package ru.nozhkin.gate.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.nozhkin.gate.client.api.StudentDataApi;
import ru.nozhkin.gate.client.ApiClient;

@Configuration
public class FeignClientConfig {

    @Bean
    public StudentDataApi someStudentApi(@Value("${data.service.url}") String baseUrl) {
        ApiClient apiClient = new ApiClient();
        apiClient.setBasePath(baseUrl);
        return apiClient.buildClient(StudentDataApi.class);
    }
}