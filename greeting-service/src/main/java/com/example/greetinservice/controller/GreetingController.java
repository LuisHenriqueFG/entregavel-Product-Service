package com.example.greetinservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    @Value("${greeting.message:Olá, bem-vindo ao sistema de carros!}")
    private String greetingMessage;

    @GetMapping("/greeting")
    public String greeting(@RequestParam(value = "name", defaultValue = "Usuário") String name) {
        return String.format("%s %s!", greetingMessage, name);
    }

    @GetMapping("/")
    public String home() {
        return "Greeting Service está funcionando! Acesse /greeting para uma mensagem personalizada.";
    }
}
