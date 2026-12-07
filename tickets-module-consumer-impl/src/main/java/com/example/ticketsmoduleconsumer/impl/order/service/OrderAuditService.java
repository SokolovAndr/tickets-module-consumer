package com.example.ticketsmoduleconsumer.impl.order.service;

import com.example.ticketsmoduleconsumer.domain.order.model.OrderAudit;
import com.example.ticketsmoduleconsumer.domain.order.repository.OrderAuditRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Сервис для работы с заказами
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderAuditService {
    private final OrderAuditRepositoryPort orderAuditRepositoryPort;

    @Transactional
    public void saveOrderAudit(OrderAudit orderAudit) {
        log.info("Сохранение аудита для заказа {} (статус: {})", orderAudit.getId(), orderAudit.getStatus());
        orderAuditRepositoryPort.save(orderAudit);
    }

}
