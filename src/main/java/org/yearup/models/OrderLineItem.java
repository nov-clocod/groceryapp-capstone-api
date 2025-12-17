package org.yearup.models;

public class OrderLineItem {
    private int orderLineItemID;
    private int orderID;
    private int productID;
    private double salesPrice;
    private int quantity;
    private double discount;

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

    public double getSalesPrice() {
        return salesPrice;
    }

    public void setSalesPrice(double salesPrice) {
        this.salesPrice = salesPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
}
