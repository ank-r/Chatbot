package org.example.trigger.controller;

import org.example.api.IAiService;
import org.springframework.ai.chat.ChatResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;



@RestController()
@CrossOrigin("*")
@RequestMapping("/api/v1/openai/")
public class DeepSeekAiController  {

    @Autowired
    @Qualifier("deepSeekIAiServiceImpl")
    private IAiService deepSeekIAiServiceImpl;
    // @Resource
    // private PgVectorStore pgVectorStore;

    @RequestMapping(value = "generate", method = RequestMethod.GET)
    public ChatResponse generate(@RequestParam String model, @RequestParam String message) {
        return deepSeekIAiServiceImpl.generate(model,message);
    }

    /**
     * curl http://localhost:8090/api/v1/openai/generate_stream?model=gpt-4o&message=1+1
     */
    @RequestMapping(value = "generate_stream", method = RequestMethod.GET)
    public Flux<ChatResponse> generateStream(@RequestParam String model, @RequestParam String message) {

        return deepSeekIAiServiceImpl.generateStream(model, message);
    }

    @RequestMapping(value = "generate_stream_rag", method = RequestMethod.GET)
    public Flux<ChatResponse> generateStreamRag(@RequestParam String model, @RequestParam String ragTag, @RequestParam String message) {

     return  null;
    }

}