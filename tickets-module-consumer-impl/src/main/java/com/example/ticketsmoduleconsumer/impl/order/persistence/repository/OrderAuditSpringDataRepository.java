package com.example.ticketsmoduleconsumer.impl.order.persistence.repository;

import com.example.ticketsmoduleconsumer.impl.order.persistence.entity.OrderAuditJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface OrderAuditSpringDataRepository extends JpaRepository<OrderAuditJpaEntity, UUID>, JpaSpecificationExecutor<OrderAuditJpaEntity> {
}
