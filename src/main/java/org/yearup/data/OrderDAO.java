package org.yearup.data;

import org.yearup.models.Order;
import org.yearup.models.OrderLineItem;
import org.yearup.models.ShoppingCart;

import java.util.List;

public interface OrderDAO {

    Order addOrder(Order order);

    OrderLineItem insertOrderItems(OrderLineItem orderLineItem);

}
