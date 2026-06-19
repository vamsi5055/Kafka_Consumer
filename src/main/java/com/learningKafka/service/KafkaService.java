package com.learningKafka.service;

import com.learningKafka.model.Customer;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private String message;

    @KafkaListener(topics="customer" ,groupId = "customer-group")
    public void consumer(Customer customer){

        message= customer + "Got the data from kafka ";
        System.out.println(message);

    }

    public String getMessage() {
        return message;
    }
}
