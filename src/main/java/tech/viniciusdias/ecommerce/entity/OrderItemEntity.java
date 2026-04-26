package tech.viniciusdias.ecommerce.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "tb_order_items")
public class OrderItemEntity {
    @EmbeddedId
    OrderItemId id;
    @Column(name = "value", nullable = false)
    private BigDecimal value;
    @Column(name = "quantity", nullable = false)
    private long quantity;

    public OrderItemEntity() {
    }

    public OrderItemId getOrderItemId() {
        return id;
    }

    public void setOrderItemId(OrderItemId id) {
        this.id = id;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public long getQuantity() {
        return quantity;
    }

    public void setQuantity(long quantity) {
        this.quantity = quantity;
    }
}
