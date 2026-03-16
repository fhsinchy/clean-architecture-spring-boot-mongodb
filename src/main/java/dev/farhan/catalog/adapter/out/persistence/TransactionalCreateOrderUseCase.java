package dev.farhan.catalog.adapter.out.persistence;

import dev.farhan.catalog.domain.model.Order;
import dev.farhan.catalog.domain.port.in.CreateOrderUseCase;
import org.springframework.transaction.annotation.Transactional;

public class TransactionalCreateOrderUseCase implements CreateOrderUseCase {

    private final CreateOrderUseCase delegate;

    public TransactionalCreateOrderUseCase(CreateOrderUseCase delegate) {
        this.delegate = delegate;
    }

    @Transactional
    @Override
    public Order execute(CreateOrderCommand command) {
        return delegate.execute(command);
    }
}
