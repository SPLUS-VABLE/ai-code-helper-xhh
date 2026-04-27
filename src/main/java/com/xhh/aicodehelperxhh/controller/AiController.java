package com.xhh.aicodehelperxhh.controller;


import com.xhh.aicodehelperxhh.ai.AiCodeHelperService;
import com.xhh.aicodehelperxhh.ai.annotation.MyPointCutAnnotation;
import dev.langchain4j.service.UserMessage;
import jakarta.annotation.Resource;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/ai")
public class AiController {

    @Resource
    private AiCodeHelperService aiCodeHelperService;

    @GetMapping("/chat")
    @MyPointCutAnnotation(value = "controller≤„¥Ú”°»’÷æ:")
    public Flux<ServerSentEvent<String>> chat(int memoryId, String userMessage) {
        return aiCodeHelperService.chatStream(memoryId, userMessage).
                map(chunk -> ServerSentEvent.<String>builder().
                        data(chunk).
                        build());

    }
}
