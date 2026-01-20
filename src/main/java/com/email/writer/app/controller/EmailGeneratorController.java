package com.email.writer.app.controller;

import com.email.writer.app.model.EmailRequest;
import com.email.writer.app.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/email")
public class EmailGeneratorController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/reply")
    public ResponseEntity<Map<String, String>> generateReply(@RequestBody EmailRequest request) {
        // Check if emailContent or tone is missing
        if (request.getEmailContent() == null || request.getTone() == null) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "emailContent and tone are required");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        // Generate the reply
        String reply = emailService.generateReply(request.getEmailContent(), request.getTone());

        // Prepare and return response
        Map<String, String> response = new HashMap<>();
        response.put("reply", reply);
        return ResponseEntity.ok(response);
    }
}
