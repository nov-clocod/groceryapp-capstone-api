package org.yearup.models;

import java.math.BigDecimal;

public class OrderLineItem {
    private int orderLineItemID;
    private int orderID;
    private int productID;
    private BigDecimal salesPrice;
    private int quantity;
    private BigDecimal discount;

    public OrderLineItem() {
    }

    public OrderLineItem(int orderID, int productID, BigDecimal salesPrice, int quantity, BigDecimal discount) {
        this.orderID = orderID;
        this.productID = productID;
        this.salesPrice = salesPrice;
        this.quantity = quantity;
        this.discount = discount;
    }

    public OrderLineItem(int orderLineItemID, int orderID, int productID, BigDecimal salesPrice, int quantity, BigDecimal discount) {
        this.orderLineItemID = orderLineItemID;
        this.orderID = orderID;
        this.productID = productID;
        this.salesPrice = salesPrice;
        this.quantity = quantity;
        this.discount = discount;
    }

    public int getOrderLineItemID() {
        return orderLineItemID;
    }

    public void setOrderLineItemID(int orderLineItemID) {
        this.orderLineItemID = orderLineItemID;
    }

    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public BigDecimal getSalesPrice() {
        return salesPrice;
    }

    public void setSalesPrice(BigDecimal salesPrice) {
        this.salesPrice = salesPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }
}
