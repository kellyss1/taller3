package com.programacion.taller3.langchain4j;

import dev.langchain4j.model.openai.OpenAiChatModel;

public class ChatModelMain {

    final static  String BASE_URL = "https://api.groq.com/openai/v1/chat/completions";
    final static String KEY = "";
    final static String MODEL = "openai/gpt-oss-120b";

//    public final static  String BASE_URL = "http://127.0.0.1:9931";
//    public final static String KEY = "123";
//    public final static String MODEL = "gpt-3.5-turbo";

    static void main() {
        OpenAiChatModel chatModel = OpenAiChatModel.builder()
                .baseUrl(BASE_URL)
                .apiKey(KEY)
                .modelName(MODEL)
                .logRequests(true)
                .logResponses(true)
                .build();

        var respuesta = chatModel.chat("Qué es LangChain4j?");

        System.out.println(respuesta);
    }
}
