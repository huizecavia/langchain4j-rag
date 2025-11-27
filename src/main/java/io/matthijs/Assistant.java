package io.matthijs;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface Assistant {
    @SystemMessage("You are a developer. Answer the question in Java code")
    String ask(String question);

}

//https://docs.quarkiverse.io/quarkus-langchain4j/dev/guide-ollama.html
//https://docs.quarkiverse.io/quarkus-langchain4j/dev/quickstart-rag.html
//https://docs.quarkiverse.io/quarkus-langchain4j/dev/rag.html

//ChatModel chatModel = OpenAiChatModel.builder()
//        .apiKey(System.getenv("OPENAI_API_KEY"))
//        .modelName(GPT_4_O_MINI)
//        .build();
//
//Assistant assistant = AiServices.builder(Assistant.class)
//        .chatModel(chatModel)
//        .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
//        .contentRetriever(EmbeddingStoreContentRetriever.from(embeddingStore))
//        .build();

//String answer = assistant.chat("How to do Easy RAG with LangChain4j?");