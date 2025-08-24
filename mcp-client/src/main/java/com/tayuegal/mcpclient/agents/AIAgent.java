package com.tayuegal.mcpclient;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
public class AIAgent {

    private ChatClient chatClient;

    public AIAgent(ChatClient.Builder chatClient, ToolCallbackProvider toolCallbackProvider){
        //Par défaut, il suffit d'exécuter seulement cette action
        // this.chatClient = chatClient.build();
        //mais je veux doter mon agent d'une liste de tools, d'une mémoire, etc.
        // j'injecte donc dans le constructeur, l'objet ToolCallbackProvider qui contient déjà la liste des tools
        // qui sont exposés à ce client.
        this.chatClient = chatClient
                .defaultToolCallbacks(toolCallbackProvider)
                .defaultSystem("Answer the user's question using the provided tools")
                .build()
                ;
    }

    public String askLLM(String query){
        return chatClient.prompt()
                .user(query)
                .call()
                .content();
    }
}
