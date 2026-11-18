package com.programacion.taller3.langchain4j;

import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

record Persona(String nombre, int edad, String ciudad){

}

interface Extractor {

    @UserMessage("Extrae la informacion de contacto del siguiente texto de esta persona el nombre, edad y cuidad, devulevela en formato JSON")
    Persona extraerInformacionContacto(@V("texto") String texto);
}


public class StructuredOutputMain {
    static void main() {
        var chatModel  = OpenAiChatModel.builder()
                .baseUrl(ChatModelMain.BASE_URL)
                .apiKey(ChatModelMain.KEY)
                .modelName(ChatModelMain.MODEL)
//                .logRequests(true)
//                .logResponses(true)
                .build();

        var extractor = AiServices.builder(Extractor.class)
                .chatModel(chatModel)
                .build();

        var texto = """
                Hola mi nombre es Juan Perez. Tengo 30 años y vivo en la ciudad de Quito.
                Puedes contactarme al correo juanperez1@gmail.com
                """;

        var persona = extractor.extraerInformacionContacto(texto);
        System.out.println(persona);

    }
}
