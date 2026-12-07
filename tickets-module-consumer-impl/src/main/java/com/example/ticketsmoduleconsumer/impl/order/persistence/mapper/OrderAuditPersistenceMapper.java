package com.example.ticketsmoduleconsumer.impl.order.persistence.mapper;

import com.example.ticketsmoduleconsumer.domain.order.model.OrderAudit;
import com.example.ticketsmoduleconsumer.impl.order.persistence.entity.OrderAuditJpaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderAuditPersistenceMapper {

    OrderAuditJpaEntity toEntity(OrderAudit domain);

}
