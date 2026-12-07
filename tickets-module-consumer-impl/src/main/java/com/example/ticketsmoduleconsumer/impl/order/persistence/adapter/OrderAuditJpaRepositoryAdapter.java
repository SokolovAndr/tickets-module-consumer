package com.example.ticketsmoduleconsumer.impl.order.persistence.adapter;

import com.example.ticketsmoduleconsumer.domain.order.model.OrderAudit;
import com.example.ticketsmoduleconsumer.domain.order.repository.OrderAuditRepositoryPort;
import com.example.ticketsmoduleconsumer.impl.order.persistence.mapper.OrderAuditPersistenceMapper;
import com.example.ticketsmoduleconsumer.impl.order.persistence.repository.OrderAuditSpringDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderAuditJpaRepositoryAdapter implements OrderAuditRepositoryPort {

    private final OrderAuditSpringDataRepository springRepo;
    private final OrderAuditPersistenceMapper mapper;

    @Override
    public void save(OrderAudit orderAudit) {
        springRepo.save(mapper.toEntity(orderAudit));
    }
}
