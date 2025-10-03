package com.miagem2.bourse.bourserest;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ServiceTitre {

private RabbitTemplate rabbitTemplate;


@Value("${nomfile}")
private String nomfile;

public ServiceTitre(RabbitTemplate rabbitTemplate) {
    this.rabbitTemplate = rabbitTemplate;
}

    public String envoyer(String message) {
    this.rabbitTemplate.convertAndSend("trucdirect","ze.key",message);
        return message;
    }
}
