package dev.farhan.catalog.adapter.out.persistence;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface SpringDataMongoOrderRepository extends MongoRepository<OrderDocument, String> {
}
