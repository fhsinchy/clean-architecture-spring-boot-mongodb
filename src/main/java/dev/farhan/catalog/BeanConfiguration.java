package dev.farhan.catalog;

import dev.farhan.catalog.application.service.CreateOrderService;
import dev.farhan.catalog.application.service.GetProductCatalogService;
import dev.farhan.catalog.domain.port.in.CreateOrderUseCase;
import dev.farhan.catalog.domain.port.in.GetProductCatalogUseCase;
import dev.farhan.catalog.domain.port.out.OrderRepository;
import dev.farhan.catalog.domain.port.out.ProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public CreateOrderUseCase createOrderUseCase(ProductRepository productRepository,
                                                  OrderRepository orderRepository) {
        return new CreateOrderService(productRepository, orderRepository);
    }

    @Bean
    public GetProductCatalogUseCase getProductCatalogUseCase(ProductRepository productRepository) {
        return new GetProductCatalogService(productRepository);
    }
}
