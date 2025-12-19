package org.yearup.data;

import org.yearup.models.Order;
import org.yearup.models.OrderLineItem;

public interface OrderDAO {

    Order addOrder(Order order);

    OrderLineItem insertOrderItems(OrderLineItem orderLineItem);

}
