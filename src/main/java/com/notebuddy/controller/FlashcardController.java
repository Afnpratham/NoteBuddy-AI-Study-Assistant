package com.notebuddy.controller;

import com.notebuddy.service.AIService;
import org.springframework.web.bind.annotation.*;

@RestController
public class FlashcardController {

    private final AIService aiService;

    public FlashcardController(AIService aiService){
        this.aiService = aiService;
    }

    @GetMapping("/flashcards")
    public String getFlashcards(){
        return aiService.generateFlashcards();
    }
}