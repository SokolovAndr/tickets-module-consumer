package com.example.ticketsmoduleconsumer.impl.order.kafka;

import com.example.ticketsmoduleconsumer.domain.order.model.OrderAudit;
import com.example.ticketsmoduleconsumer.impl.order.service.OrderAuditService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderAuditKafkaListener {

    private final OrderAuditService auditService;

    @KafkaListener(topics = "order-events-topic", groupId = "tickets-consumer-group")
    public void consume(OrderAudit orderAudit) {
        log.info("Получено событие из Kafka: заказ {}", orderAudit.getId());
        auditService.saveOrderAudit(orderAudit);
    }
}
