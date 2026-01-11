package com.kafka.producer.Controller;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kafka.producer.Model.Order;

@RestController
@RequestMapping("/order")
public class ProducerController {
	
	private final KafkaTemplate<String , Order> kafkaTemplate;
	
	public ProducerController(KafkaTemplate<String, Order> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
	
	
	@PostMapping
	public String sendOrder(@RequestBody Order order) {
		kafkaTemplate.send("siparisler-topic" , order );
		return "Sipariş KAFYA'ya İletildi" + order.getFoodName();
		
	}
	
}
