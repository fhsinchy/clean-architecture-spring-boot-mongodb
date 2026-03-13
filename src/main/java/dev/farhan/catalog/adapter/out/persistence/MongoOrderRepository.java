package dev.farhan.catalog.adapter.out.persistence;

import dev.farhan.catalog.domain.model.Order;
import dev.farhan.catalog.domain.port.out.OrderRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class MongoOrderRepository implements OrderRepository {

    private final SpringDataMongoOrderRepository springDataRepository;

    public MongoOrderRepository(SpringDataMongoOrderRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public Order save(Order order) {
        OrderDocument document = OrderMapper.toDocument(order);
        OrderDocument saved = springDataRepository.save(document);
        return OrderMapper.toDomain(saved);
    }

    @Override
    public Optional<Order> findById(String id) {
        return springDataRepository.findById(id)
                .map(OrderMapper::toDomain);
    }
}
