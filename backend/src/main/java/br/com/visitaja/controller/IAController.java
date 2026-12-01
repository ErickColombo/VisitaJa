package br.com.visitaja.controller;

import dev.langchain4j.model.chat.ChatModel;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ia")
@RequiredArgsConstructor
public class IAController {

    private final ChatModel chatModel;

    public record ChatRequest(String mensagem) {}

    @PostMapping("/chat")
    public ResponseEntity<String> chat(@RequestBody ChatRequest request) {
        String resposta = chatModel.chat(request.mensagem());
        return ResponseEntity.ok(resposta);
    }
}