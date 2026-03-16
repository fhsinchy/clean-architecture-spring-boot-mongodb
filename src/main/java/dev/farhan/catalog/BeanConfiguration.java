package dev.farhan.catalog;

import dev.farhan.catalog.adapter.out.persistence.TransactionalCreateOrderUseCase;
import dev.farhan.catalog.application.service.CreateOrderService;
import dev.farhan.catalog.application.service.GetProductCatalogService;
import dev.farhan.catalog.domain.port.in.CreateOrderUseCase;
import dev.farhan.catalog.domain.port.in.GetProductCatalogUseCase;
import dev.farhan.catalog.domain.port.out.OrderRepository;
import dev.farhan.catalog.domain.port.out.ProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;

@Configuration
public class BeanConfiguration {

    @Bean
    public MongoTransactionManager transactionManager(MongoDatabaseFactory dbFactory) {
        return new MongoTransactionManager(dbFactory);
    }

    @Bean
    public CreateOrderUseCase createOrderUseCase(ProductRepository productRepository,
                                                  OrderRepository orderRepository) {
        CreateOrderService service = new CreateOrderService(productRepository, orderRepository);
        return new TransactionalCreateOrderUseCase(service);
    }

    @Bean
    public GetProductCatalogUseCase getProductCatalogUseCase(ProductRepository productRepository) {
        return new GetProductCatalogService(productRepository);
    }
}
