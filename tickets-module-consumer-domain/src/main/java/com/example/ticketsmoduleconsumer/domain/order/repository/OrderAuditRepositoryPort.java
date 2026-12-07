package com.example.ticketsmoduleconsumer.domain.order.repository;

import com.example.ticketsmoduleconsumer.domain.order.model.OrderAudit;

public interface OrderAuditRepositoryPort {

    void save(OrderAudit orderAudit);

}