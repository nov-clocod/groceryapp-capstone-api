package org.yearup.data;

import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;

public interface ShoppingCartDao {

    ShoppingCart getCartByUserID(int userID);

    ShoppingCart insertCartItem(int userID, int productID);

    ShoppingCart updateCart(int userID, int productID, ShoppingCartItem shoppingCartItem);

    ShoppingCart emptyCart(int userID);
}
