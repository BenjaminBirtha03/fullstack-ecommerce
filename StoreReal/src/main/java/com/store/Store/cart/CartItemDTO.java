package com.store.Store.cart;

import java.math.BigDecimal;

public class CartItemDTO {
    private Integer productId;
    private String productName;
    private BigDecimal productPrice;
    private Integer quantity;
    private String mainImageUrl; //NEW

    public CartItemDTO(Integer productId, String productName, BigDecimal productPrice, Integer quantity, String mainImageUrl) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.quantity = quantity;
        this.mainImageUrl = mainImageUrl;
    }

    public Integer getProductId() {
        return productId;
    }
    public String getProductName() {
        return productName;
    }
    public BigDecimal getProductPrice() {
        return productPrice;
    }
    public Integer getQuantity() {
        return quantity;
    }

    public String getMainImageUrl() {
        return mainImageUrl;
    }
}
