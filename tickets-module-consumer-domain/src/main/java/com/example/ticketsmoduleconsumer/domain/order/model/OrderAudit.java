package com.example.ticketsmoduleconsumer.domain.order.model;

import com.example.ticketsmoduleconsumer.domain.common.model.CommonModel;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class OrderAudit extends CommonModel {
    private UUID ticketId;
    private UUID userId;
    private OrderAuditStatusEnum status;
    private BigDecimal price;

    private OffsetDateTime reservedUntil;
    private OffsetDateTime paidAt;
    private OffsetDateTime canceledAt;
    private OffsetDateTime refundedAt;

}
