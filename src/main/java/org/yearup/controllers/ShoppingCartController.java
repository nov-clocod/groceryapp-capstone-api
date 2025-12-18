package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.data.ProductDao;
import org.yearup.data.ShoppingCartDao;
import org.yearup.data.UserDao;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.models.User;

import java.security.Principal;

/**
 * REST controller for authenticated users to manage their shopping cart operations
 * Principal object is used to get the current authenticated user
 */
@RestController
@PreAuthorize("isAuthenticated()")
@RequestMapping("/cart")
@CrossOrigin
public class ShoppingCartController {

    private ShoppingCartDao shoppingCartDao;
    private UserDao userDao;
    private ProductDao productDao;

    @Autowired
    public ShoppingCartController(ShoppingCartDao shoppingCartDao, UserDao userDao, ProductDao productDao) {
        this.shoppingCartDao = shoppingCartDao;
        this.userDao = userDao;
        this.productDao = productDao;
    }

    @GetMapping
    public ShoppingCart getCart(Principal principal) {
        try {
            String userName = principal.getName();
            User user = userDao.getByUserName(userName);
            int userID = user.getId();

            return shoppingCartDao.getCartByUserID(userID);
        } catch(Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Oops... our bad.");
        }
    }

    @PostMapping("products/{productID}")
    @ResponseStatus(HttpStatus.CREATED)
    public ShoppingCart insertCartItem(Principal principal, @PathVariable int productID) {
        try {
            String userName = principal.getName();
            User user = userDao.getByUserName(userName);
            int userID = user.getId();

            return shoppingCartDao.insertCartItem(userID, productID);
        } catch(Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Oops... our bad.");
        }
    }

    @PutMapping("products/{productID}")
    public ShoppingCart updateCartItem(Principal principal, @PathVariable int productID, @RequestBody ShoppingCartItem shoppingCartItem) {
        try {
            String userName = principal.getName();
            User user = userDao.getByUserName(userName);
            int userID = user.getId();

            return shoppingCartDao.updateCart(userID, productID, shoppingCartItem);
        } catch(Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Oops... our bad.");
        }
    }

    @DeleteMapping()
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCart(Principal principal) {
        try {
            String userName = principal.getName();
            User user = userDao.getByUserName(userName);
            int userID = user.getId();

            shoppingCartDao.emptyCart(userID);
        } catch(Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Oops... our bad.");
        }
    }
}
