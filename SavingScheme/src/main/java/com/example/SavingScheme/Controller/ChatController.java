package com.example.SavingScheme.Controller;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
@RestController("/chat")
public class ChatController {
      @Autowired
    private ChatClient chatClient;
   @PostMapping("/query")
    public String ask(@RequestBody String myquestion) {

        return chatClient.prompt(myquestion).call().content();

    }  
}
