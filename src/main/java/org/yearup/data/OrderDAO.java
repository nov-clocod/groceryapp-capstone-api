package org.yearup.data;

import org.yearup.models.Order;
import org.yearup.models.ShoppingCart;

public interface OrderDAO {

    Order addOrder(Order order);

    void insertOrderItems(int UserID, ShoppingCart shoppingCart);

}
