package com.example.TestSendingEmailMessage;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
public class Controller {

    private final ServiceSendingMessage serviceSendingMessage;

    public Controller(ServiceSendingMessage serviceSendingMessage) {
        this.serviceSendingMessage = serviceSendingMessage;
    }

    @GetMapping("/test")
    public Mono<String> test() {
        return Mono.just("Hello, World!");
    }

    @PostMapping("/send")
    public Mono<Void> sendEmail(@RequestBody SendDTO sendDTO) {
        return serviceSendingMessage.sendText("1hack2r.34@gmail.com","test",sendDTO.getText());
    }
}

class SendDTO{
    private String text;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}