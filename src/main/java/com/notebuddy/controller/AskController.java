package com.notebuddy.controller;

import com.notebuddy.service.AIService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class AskController {

    private final AIService aiService;

    public AskController(AIService aiService){
        this.aiService = aiService;
    }

    @PostMapping("/ask")
    public String askQuestion(@RequestBody Map<String, String> body){

        String question = body.get("question");

        return aiService.askQuestion(question);
    }
}
