package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.data.OrderDAO;
import org.yearup.data.ProfileDao;
import org.yearup.data.ShoppingCartDao;
import org.yearup.data.UserDao;
import org.yearup.models.*;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

/**
 * REST controller processing order request for authenticated users
 */
@RestController
@PreAuthorize("isAuthenticated()")
@RequestMapping("/orders")
@CrossOrigin
public class OrderController {

    private OrderDAO orderDAO;
    private ShoppingCartDao shoppingCartDao;
    private UserDao userDao;
    private ProfileDao profileDao;

    @Autowired
    public OrderController(OrderDAO orderDAO, ShoppingCartDao shoppingCartDao, UserDao userDao, ProfileDao profileDao) {
        this.orderDAO = orderDAO;
        this.shoppingCartDao = shoppingCartDao;
        this.userDao = userDao;
        this.profileDao = profileDao;
    }

    /**
     * Post request combined with business logic to add current user's order to database,
     * add each shopping cart items to database, and clear the shopping cart
     * @param principal current authenticated user
     * @return full Order object
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order createNewOrder(Principal principal) {
        try {
            List<OrderLineItem> allOrderItems = new ArrayList<>();

            String userName = principal.getName();
            User user = userDao.getByUserName(userName);
            int userID = user.getId();

            Profile profile = profileDao.getByUserID(userID);

            Order order = orderDAO.addOrder(new Order(profile.getUserId(), profile.getAddress(), profile.getCity(), profile.getState(), profile.getZip()));

            ShoppingCart shoppingCart = shoppingCartDao.getCartByUserID(userID);

            for (ShoppingCartItem shoppingCartItem : shoppingCart.getItems().values()) {
                OrderLineItem orderLineItem = orderDAO.insertOrderItems(new OrderLineItem(order.getOrderId(), shoppingCartItem.getProductId(), shoppingCartItem.getLineTotal(), shoppingCartItem.getQuantity(), shoppingCartItem.getDiscountPercent()));
                allOrderItems.add(orderLineItem);
            }

            shoppingCartDao.emptyCart(userID);

            return order;
        } catch(Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Oops... our bad.");
        }
    }
}
