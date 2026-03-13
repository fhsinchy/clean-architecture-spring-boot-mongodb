package dev.farhan.catalog.adapter.out.persistence;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface SpringDataMongoProductRepository extends MongoRepository<ProductDocument, String> {
}
