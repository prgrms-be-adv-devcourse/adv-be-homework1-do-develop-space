package com.example.homework.order.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Schema(description = "주문 정보")
@Getter
@Entity
@Table(name = "\"purchase_order\"", schema = "public")
@JsonIgnoreProperties(value = {"id", "createdAt", "updatedAt", "status"}, allowSetters = true)
public class PurchaseOrder {

    @Schema(description = "주문 UUID")
    @Id
    private UUID id;

    @Schema(description = "제품 UUID")
    @Column(name = "product_id", nullable = false)
    private UUID productId;

    @Schema(description = "판매자 UUID")
    @Column(name = "seller_id", nullable = false)
    private UUID sellerId;

    @Schema(description = "구매자 UUID")
    @Column(name = "member_id", nullable = false)
    private UUID memberId;

    @Schema(description = "주문 가격")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Schema(description = "주문 상태")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PurchaseOrderStatus status;

    @Schema(description = "주문 생성 날짜")
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Schema(description = "주문 수정 날짜")
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    protected PurchaseOrder() {
    }

    private PurchaseOrder(UUID id,
                          UUID productId,
                          UUID sellerId,
                          UUID memberId,
                          BigDecimal amount,
                          PurchaseOrderStatus status) {
        this.id = id;
        this.productId = productId;
        this.sellerId = sellerId;
        this.memberId = memberId;
        this.amount = amount;
        this.status = status;
    }

    public static PurchaseOrder create(UUID productId,
                                       UUID sellerId,
                                       UUID memberId,
                                       BigDecimal amount,
                                       PurchaseOrderStatus status) {
        return new PurchaseOrder(UUID.randomUUID(), productId, sellerId, memberId, amount, status);
    }

    public void updateStatus(PurchaseOrderStatus status) {
        this.status = status;
    }

    public void markPaid() {
        this.status = PurchaseOrderStatus.PAID;
    }

    @PrePersist
    public void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        if (id == null) {
            id = UUID.randomUUID();
        }
        createdAt = now;
        updatedAt = now;
        if (status == null) {
            status = PurchaseOrderStatus.CREATED;
        }
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}