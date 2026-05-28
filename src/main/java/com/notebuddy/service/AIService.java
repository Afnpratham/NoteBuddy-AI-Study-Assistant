package com.notebuddy.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.Map;
import java.util.Objects;

@Service
public class AIService {

    private String storedNotes = "";

    public String summarize(String text){

        storedNotes = text;

        RestTemplate restTemplate = new RestTemplate();

        String url = "http://localhost:11434/api/generate";

        Map<String, Object> request = Map.of(
                "model", "llama3",
                "prompt", "Summarize the following notes clearly and briefly:\n" + text,
                "stream", false
        );

        return sendRequest(restTemplate, url, request);
    }

    public String askQuestion(String question){

        RestTemplate restTemplate = new RestTemplate();

        String url = "http://localhost:11434/api/generate";

        String prompt =
                "Use the following study notes to answer the question clearly.\n\n"
                        + storedNotes
                        + "\n\nQuestion: "
                        + question;

        Map<String, Object> request = Map.of(
                "model", "llama3",
                "prompt", prompt,
                "stream", false
        );

        return sendRequest(restTemplate, url, request);
    }

    public String generateFlashcards(){

        RestTemplate restTemplate = new RestTemplate();

        String url = "http://localhost:11434/api/generate";

        String prompt =
                "Create 5 flashcards from the following notes.\n\n"
                        + storedNotes +
                        "\n\nFormat:\nQ: question\nA: answer";

        Map<String, Object> request = Map.of(
                "model", "llama3",
                "prompt", prompt,
                "stream", false
        );

        return sendRequest(restTemplate, url, request);
    }

    private String sendRequest(RestTemplate restTemplate, String url, Map<String, Object> request){

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(request, headers);

        @SuppressWarnings("null")
        ResponseEntity<String> response =
                restTemplate.postForEntity(url, entity, String.class);

        String body = Objects.toString(response.getBody(), "No response from AI");

        int start = body.indexOf("\"response\":\"") + 12;
        int end = body.indexOf("\",\"done");

        if(start < 12 || end == -1){
            return body;
        }

        return body.substring(start, end).replace("\\n", "\n");
    }
}