package com.notebuddy.controller;

import com.notebuddy.service.AIService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

@RestController
public class UploadController {

    private final AIService aiService;

    public UploadController(AIService aiService){
        this.aiService = aiService;
    }

    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file){

        try{

            PDDocument document = PDDocument.load(file.getInputStream());

            PDFTextStripper pdfStripper = new PDFTextStripper();

            String text = pdfStripper.getText(document);

            document.close();

            return aiService.summarize(text);

        }catch(IOException e){

            return "Error reading PDF: " + e.getMessage();

        }

    }
}