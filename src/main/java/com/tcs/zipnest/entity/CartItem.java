package com.tcs.zipnest.entity;

/** Entity for table "cart_item". */
public class CartItem {
    private Long id;
    private Long cartId;
    private Long productId;
    private Integer quantity;

    public CartItem() {}

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Long getCartId() { return cartId; }
    public void setCartId(Long value) { this.cartId = value; }
    public Long getProductId() { return productId; }
    public void setProductId(Long value) { this.productId = value; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer value) { this.quantity = value; }

    @Override
    public String toString() {
        return "CartItem{id=" + id + "}";
    }
}
