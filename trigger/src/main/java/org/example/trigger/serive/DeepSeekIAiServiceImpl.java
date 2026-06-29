package org.example.trigger.serive;

import lombok.RequiredArgsConstructor;
import org.example.api.IAiService;
import org.springframework.ai.chat.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

/**
 * @ClassName DeepSeekIAiServiceImpl
 * @Description
 * @Author admin
 * @Time 2026/6/29 10:33
 * @Version 1.0
 */
@Service
@RequiredArgsConstructor
public class DeepSeekIAiServiceImpl implements IAiService {

    private final OpenAiChatClient chatModel;

    @Override
    public ChatResponse generate(String model, String message) {

        return chatModel.call(new Prompt(
                message,
                OpenAiChatOptions.builder()
                        .withModel(model)
                        .build()
        ));
    }

    @Override
    public Flux<ChatResponse> generateStream(String model, String message) {



        return chatModel.stream(new Prompt(
                message,
                OpenAiChatOptions.builder()
                        .withModel(model)
                        .build()
        ));
    }
}
