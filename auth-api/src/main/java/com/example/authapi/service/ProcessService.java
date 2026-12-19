package com.example.authapi.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.authapi.dto.ProcessRequest;
import com.example.authapi.dto.ProcessResponse;
import com.example.authapi.entity.ProcessingLog;
import com.example.authapi.repository.ProcessingLogRepository;
import com.example.authapi.repository.UserRepository;

@Service
public class ProcessService {

    private final UserRepository userRepository;
    private final ProcessingLogRepository logRepository;
    private final RestClient restClient = RestClient.create();

    @Value("${data-api.url}")
    private String dataApiUrl;

    @Value("${internal.token}")
    private String internalToken;

    public ProcessService(UserRepository userRepository,
                          ProcessingLogRepository logRepository) {
        this.userRepository = userRepository;
        this.logRepository = logRepository;
    }

    public ProcessResponse process(String email, ProcessRequest request) {

        String result = restClient.post()
            .uri(dataApiUrl)
            .header("X-Internal-Token", internalToken)
            .body(request)
            .retrieve()
            .body(ProcessResponse.class)
            .result();

        var user = userRepository.findByEmail(email).orElseThrow();

        logRepository.save(new ProcessingLog(
            user.getId(), request.text(), result
        ));

        return new ProcessResponse(result);
    }
}
