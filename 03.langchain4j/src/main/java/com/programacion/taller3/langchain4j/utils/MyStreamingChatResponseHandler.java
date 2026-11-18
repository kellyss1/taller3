package com.programacion.taller3.langchain4j.utils;

import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.chat.response.StreamingChatResponseHandler;

import java.util.concurrent.atomic.AtomicInteger;

public class MyStreamingChatResponseHandler implements StreamingChatResponseHandler {

    private final AtomicInteger count;

    public MyStreamingChatResponseHandler(AtomicInteger count) {
        this.count = count;
    }

    @Override
    public void onPartialResponse(String partialResponse) {
        System.out.print(partialResponse);
    }

    @Override
    public void onCompleteResponse(ChatResponse completeResponse) {
        System.out.println();
        System.out.println("Streaming completed successfully");
        count.decrementAndGet(); // Resta 1 cuando termina correctamente
    }

    @Override
    public void onError(Throwable error) {
        System.out.println("\nError occurred during streaming: " + error.getLocalizedMessage());
        error.printStackTrace();
        count.decrementAndGet(); // Resta 1 también si hay error para no bloquear el main
    }
}