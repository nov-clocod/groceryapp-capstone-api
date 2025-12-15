package org.yearup.data;

import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;

public interface ShoppingCartDao {

    ShoppingCart getCartByUserID(int userID);

    ShoppingCart insertCart(int userID, int productID);

    void updateCart(int productID, ShoppingCartItem shoppingCartItem);

    void deleteCart(int userID);
}
