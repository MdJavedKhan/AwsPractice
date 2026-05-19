package com.practice.aws.sqs;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SqsItemRepository extends MongoRepository<SqsItem, String> {

}
