package com.chat.application.controller;


import com.chat.application.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatController {

//it means that whenever the message is send to  /app/sendMessage and the mesage s sprocessed to the then send to the topic/message
    @MessageMapping("/sendMessage")
    @SendTo("/topic/messages")
    public ChatMessage sendMessage(ChatMessage message){
        return message;
    }


    @GetMapping("chat")
    public String chat(){
        return "chat";
    }
}
