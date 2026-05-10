package com.fitness.chatbot;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("/api/qna")
@CrossOrigin(origins = "http://localhost:3000")
public class AiController {
    private final QnaService qnaService;
    @PostMapping("/ask")
    public ResponseEntity<String> askquestion(@RequestBody Map<String,String> playload){
          String question=playload.get("question");
          String answer=qnaService.getAnswer(question);
        return ResponseEntity.ok(answer);
    }
}
