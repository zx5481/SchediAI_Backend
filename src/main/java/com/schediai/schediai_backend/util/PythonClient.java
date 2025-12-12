package com.schediai.schediai_backend.util;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PythonClient {

    private final String PYTHON_URL = "http://localhost:5000/query";

    public String sendQuery(String question) {

        try {
            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String jsonBody = "{ \"question\": \"" + question + "\" }";

            HttpEntity<String> entity = new HttpEntity<>(jsonBody, headers);

            // Python 서버로 요청
            String response = restTemplate.postForObject(PYTHON_URL, entity, String.class);

            // Python 응답이 비어있으면 기본 답변
            if (response == null || response.isBlank()) {
                return "{ \"answer\": \"현재 AI 서버가 응답하지 않아 기본 답변을 제공합니다.\" }";
            }

            return response;

        } catch (Exception e) {
            // 예외가 발생해도 기본 답변 제공
            return "{ \"answer\": \"현재 AI 서버가 작동하지 않아 기본 응답을 제공합니다.\" }";
        }
    }
}