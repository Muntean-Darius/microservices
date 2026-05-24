package com.example.taskservice.client;

import com.example.taskservice.config.UserServiceProperties;
import com.example.taskservice.exception.UserNotFoundException;
import com.example.taskservice.exception.UserServiceUnavailableException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class UserServiceClient {
    private static final Logger logger = LoggerFactory.getLogger(UserServiceClient.class);

    private final RestTemplate restTemplate;
    private final UserServiceProperties properties;

    public void ensureUserExists(Long userId) {
        String url = properties.baseUrl() + "/users/{id}";
        try {
            logger.info("Checking user {} via user-service", userId);
            restTemplate.getForEntity(url, Void.class, userId);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new UserNotFoundException(userId);
        } catch (HttpStatusCodeException ex) {
            HttpStatusCode status = ex.getStatusCode();
            throw new UserServiceUnavailableException("User service responded with status " + status.value());
        } catch (RestClientException ex) {
            throw new UserServiceUnavailableException("User service unavailable");
        }
    }
}
