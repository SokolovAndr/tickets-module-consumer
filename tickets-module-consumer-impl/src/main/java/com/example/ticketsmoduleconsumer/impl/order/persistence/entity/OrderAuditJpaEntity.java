package com.example.ticketsmoduleconsumer.impl.order.persistence.entity;

import com.example.ticketsmoduleconsumer.domain.order.model.OrderAuditStatusEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.Comment;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Сущность заказа.
 *
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
@Entity
@Table(name = "orders_audit")
@Comment("Сущность аудита заказа")
public class OrderAuditJpaEntity {

    /**
     * Идентификатор
     */
    @Id
    @Comment("Идентификатор")
    @Column(name = "id")
    private UUID id;

    /**
     * Идентификатор билета
     */
    @Comment("Идентификатор билета")
    @Column(name = "ticket_id", nullable = false)
    private UUID ticketId;

    /**
     * Идентификатор пользователя
     */
    @Comment("Идентификатор пользователя")
    @Column(name = "user_id", nullable = false)
    private UUID userId;

    /**
     * Цена
     */
    @Comment("Цена")
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    /**
     * Статус
     */
    @Comment("Статус")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private OrderAuditStatusEnum status;

    /**
     * Забронировано до
     */
    @Comment("Забронировано до")
    @Column(name = "reserved_until")
    private OffsetDateTime reservedUntil;

    /**
     * Дата оплаты
     */
    @Comment("Дата оплаты")
    @Column(name = "paid_at")
    private OffsetDateTime paidAt;

    /**
     * Дата отмены
     */
    @Comment("Дата отмены")
    @Column(name = "canceled_at")
    private OffsetDateTime canceledAt;

    /**
     * Дата возврата
     */
    @Comment("Дата возврата")
    @Column(name = "refunded_at")
    private OffsetDateTime refundedAt;

    /**
     * Дата создания
     */
    @Comment("Дата создания")
    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    /**
     * Дата обновления
     */
    @Comment("Дата обновления")
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

}
