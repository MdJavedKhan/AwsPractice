package com.practice.aws.sqs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SqsItemService {

	@Autowired
	private SqsItemRepository repo;
	
	public void createItem(SqsItem item) {
		repo.save(item);
	}
	
}
