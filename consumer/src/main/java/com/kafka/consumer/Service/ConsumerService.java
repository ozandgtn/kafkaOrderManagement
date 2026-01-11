package com.kafka.consumer.Service;

import com.kafka.consumer.Model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;



@Service
public class ConsumerService {
	
	@KafkaListener(topics = "siparisler-topic" , groupId = "asci-grubu-3")
	public void siparisiYakala(Order order) {
		System.out.println("---------------------------------");
        System.out.println("AŞÇI: Mutfak robotu siparişi çözdü!");
        System.out.println("Yemek: " + order.getFoodName());
        System.out.println("Adet: " + order.getPieces());
        System.out.println("Fiyat: " + order.getPrice() + " TL");
        System.out.println("Adres: " + order.getAddress());
        System.out.println("---------------------------------");
	}

}
