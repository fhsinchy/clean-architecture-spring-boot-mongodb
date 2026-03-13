package dev.farhan.catalog.application.service;

import dev.farhan.catalog.domain.model.Product;
import dev.farhan.catalog.domain.port.in.GetProductCatalogUseCase;
import dev.farhan.catalog.domain.port.out.ProductRepository;

import java.util.List;

public class GetProductCatalogService implements GetProductCatalogUseCase {

    private final ProductRepository productRepository;

    public GetProductCatalogService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> execute() {
        return productRepository.findAll();
    }
}
