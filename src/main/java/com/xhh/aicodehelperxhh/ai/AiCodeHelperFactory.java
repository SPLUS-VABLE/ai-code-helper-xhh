package com.xhh.aicodehelperxhh.ai;


import com.xhh.aicodehelperxhh.ai.tools.InterviewQuestionTool;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.spring.AiService;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiCodeHelperFactory {
    @Resource
    private ChatModel myQwenChatModel;

    @Resource
    private ContentRetriever contentRetriever;

    @Resource
    private StreamingChatModel qwenStreamingChatModel;

    @Bean
    public AiCodeHelperService aiCodeHelperService() {
        //会话记忆
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);

        //构造AI Service
        AiCodeHelperService aiCodeHelperService = AiServices.builder(AiCodeHelperService.class)
                .chatModel(myQwenChatModel)
                .streamingChatModel(qwenStreamingChatModel) //流式输出
                .chatMemory(chatMemory)
                .chatMemoryProvider(memoryId ->MessageWindowChatMemory.withMaxMessages(10))
                .contentRetriever(contentRetriever) // RAG搜索增强生成
                .tools(new InterviewQuestionTool()) // 工具调用
//                .chatMemoryProvider(memoryId-> MessageWindowChatMemory.withMaxMessages(10))
                .build();
        return aiCodeHelperService;
//        return AiServices.create(AiCodeHelperService.class,qwenChatModel);
    }
}
