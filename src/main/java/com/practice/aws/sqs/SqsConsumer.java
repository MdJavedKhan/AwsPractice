package com.practice.aws.sqs;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import io.awspring.cloud.sqs.annotation.SqsListener;

@Component
public class SqsConsumer {

	@Autowired
	private SqsItemService service;
	
	@SqsListener("FirstQueue")
	public void recieveMessage(@Payload ItemMessage msg) {
		SqsItem sqsItem = new SqsItem();
		
		sqsItem.setName(msg.getName());
		sqsItem.setBrand(msg.getBrand());
		sqsItem.setCategory(msg.getCategory());
		sqsItem.setPrice(msg.getPrice());
		
		service.createItem(sqsItem);
		
	}
}
