package com.tcs.zipnest.entity;

/** Entity for table "order_item". */
public class OrderItem {
    private Long id;
    private Long orderId;
    private Long productId;
    private Long batchId;
    private String productName;
    private Integer quantity;
    private Long mrpPaise;
    private Integer discountPct;
    private Long unitPricePaise;
    private Long lineTotalPaise;

    public OrderItem() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long value) { this.orderId = value; }
    public Long getProductId() { return productId; }
    public void setProductId(Long value) { this.productId = value; }
    public Long getBatchId() { return batchId; }
    public void setBatchId(Long value) { this.batchId = value; }
    public String getProductName() { return productName; }
    public void setProductName(String value) { this.productName = value; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer value) { this.quantity = value; }
    public Long getMrpPaise() { return mrpPaise; }
    public void setMrpPaise(Long value) { this.mrpPaise = value; }
    public Integer getDiscountPct() { return discountPct; }
    public void setDiscountPct(Integer value) { this.discountPct = value; }
    public Long getUnitPricePaise() { return unitPricePaise; }
    public void setUnitPricePaise(Long value) { this.unitPricePaise = value; }
    public Long getLineTotalPaise() { return lineTotalPaise; }
    public void setLineTotalPaise(Long value) { this.lineTotalPaise = value; }

    @Override
    public String toString() {
        return "OrderItem{id=" + id + "}";
    }
}
