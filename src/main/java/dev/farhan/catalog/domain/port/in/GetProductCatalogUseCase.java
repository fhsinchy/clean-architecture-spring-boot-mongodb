package dev.farhan.catalog.domain.port.in;

import dev.farhan.catalog.domain.model.Product;

import java.util.List;

public interface GetProductCatalogUseCase {

    List<Product> execute();
}
