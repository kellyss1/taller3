package com.programacion.taller3.langchain4j;

import com.programacion.taller3.langchain4j.utils.AsisitenteProgramacion;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

public class AiServiceMain {
    static void main() {
        var chatModel  = OpenAiChatModel.builder()
                .baseUrl(ChatModelMain.BASE_URL)
                .apiKey(ChatModelMain.KEY)
                .modelName(ChatModelMain.MODEL)
//                .logRequests(true)
//                .logResponses(true)
                .build();

        var asistente = AiServices.create(AsisitenteProgramacion.class, chatModel);

        var respuesta = asistente.responderPregunta("Qué es LangChain4j?");

        System.out.println(respuesta);

        String contexto = """
                Para obtener el título de Ingeniero en Sistemas en la Universidad Central del Ecuador, 
                debes cumplir con los requisitos académicos establecidos, aprobar todas las asignaturas 
                del plan de estudios, realizar el trabajo de titulación (tesis o proyecto), y cumplir 
                con los trámites administrativos correspondientes en la facultad.
                """;
        var respuesta2 = asistente.consultar("Cuales son los requisitos de titulacion?", contexto);

        System.out.println(respuesta2);


    }
}
