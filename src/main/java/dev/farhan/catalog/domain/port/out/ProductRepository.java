package dev.farhan.catalog.domain.port.out;

import dev.farhan.catalog.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(String id);

    List<Product> findAll();

    Product save(Product product);
}
