package ayshirv.com.masteringbackendchatgpt.controller;

import com.azure.core.annotation.Get;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AIController {

    private final ChatClient chatClient;

    @GetMapping("/chat/{message}")
    public String getResponse(@PathVariable String message) {

        var chatResponse = chatClient
                .prompt()
                .user(message)
                .call()
                .chatResponse();

        Integer totalTokens=
                chatResponse.getMetadata().getUsage().getTotalTokens();

        System.out.printf("Total Tokens Used: %d%n", totalTokens);

        return chatResponse.getResult()
                .getOutput()
                .getText();
    }

}
