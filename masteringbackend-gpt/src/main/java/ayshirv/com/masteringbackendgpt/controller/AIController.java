package ayshirv.com.masteringbackendgpt.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AIController {

    private final ChatClient chatClient;

    @GetMapping("/chat/{message}")
    public String getResponse(@PathVariable String message) {

        ChatResponse response = chatClient
                .prompt()
                .user(message)
                .call()
                .chatResponse();

        Integer totalTokens =
                response.getMetadata().getUsage().getTotalTokens();

        System.out.println("Total Tokens Used: " + totalTokens);

        return response.getResult()
                .getOutput()
                .getText();
    }
}