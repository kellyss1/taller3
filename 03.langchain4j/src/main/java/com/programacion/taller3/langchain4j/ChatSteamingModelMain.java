package com.programacion.taller3.langchain4j;

import com.programacion.taller3.langchain4j.utils.MyStreamingChatResponseHandler;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;

import java.util.concurrent.atomic.AtomicInteger;

public class ChatSteamingModelMain {

    static void main(String[] args) throws InterruptedException {
        var chatModel = OpenAiStreamingChatModel.builder()
                .baseUrl(ChatModelMain.BASE_URL)
                .apiKey(ChatModelMain.KEY)
                .modelName(ChatModelMain.MODEL)
                .build();

        // Inicializamos en 1 porque enviaremos 1 petición asíncrona
        AtomicInteger count = new AtomicInteger(1);

        chatModel.chat("Qué es LangChain4j?", new MyStreamingChatResponseHandler(count));

        // Espera activa hasta que el handler decremente el contador a 0
        while (count.get() > 0) {
            Thread.sleep(100); // Evita saturar la CPU mientras espera
        }
    }
}