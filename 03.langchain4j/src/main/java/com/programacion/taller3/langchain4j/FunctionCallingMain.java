package com.programacion.taller3.langchain4j;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;

import java.time.LocalDateTime;

class MisHerramientas {
    @Tool("Obtiene la hora y fecha actual")
    String obtenerFechaHora() {
        return LocalDateTime.now().toString();
    }
}

interface MiAsistente {
    @SystemMessage("Eres un asitente util. Utiliza las herramientas disponibles para responder a las pregutas del usuario")
    String chat(String message);
}

public class FunctionCallingMain {
    static void main() {
        var chatModel  = OpenAiChatModel.builder()
                .baseUrl(ChatModelMain.BASE_URL)
                .apiKey(ChatModelMain.KEY)
                .modelName(ChatModelMain.MODEL)
                .logRequests(true)
                .logResponses(true)
                .build();

        var asistente = AiServices.builder(MiAsistente.class)
                .chatModel(chatModel)
                .tools(new MisHerramientas())
                .build();

        var respuesta = asistente.chat("Qué hora es?");
        System.out.println(respuesta);
    }
}
