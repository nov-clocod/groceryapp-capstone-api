package org.yearup.data.mysql;

import org.springframework.stereotype.Component;
import org.yearup.data.ShoppingCartDao;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.*;

/**
 * Shopping cart DAO (Data Access Object) class manages all data access to shopping_cart table in database
 */
@Component
public class MySqlShoppingCartDao extends MySqlDaoBase implements ShoppingCartDao {

    public MySqlShoppingCartDao(DataSource dataSource) {
        super(dataSource);
    }

    /**
     * Queries the shopping_cart and products table for product information
     * @param userID the user ID
     * @return full shopping cart object for a certain user
     */
    @Override
    public ShoppingCart getCartByUserID(int userID) {
        ShoppingCart shoppingCart = new ShoppingCart();

        String getQuery = """
                SELECT *
                FROM shopping_cart as sc
                INNER JOIN products as p ON sc.Product_ID = p.Product_ID
                WHERE User_ID = ?
                """;

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(getQuery)
             ) {
            preparedStatement.setInt(1, userID);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    ShoppingCartItem shoppingCartItem = new ShoppingCartItem();
                    int productID = resultSet.getInt("Product_ID");
                    String productName = resultSet.getString("Name");
                    BigDecimal productPrice = resultSet.getBigDecimal("Price");
                    int productCategoryID = resultSet.getInt("Category_ID");
                    String productDescription = resultSet.getString("Description");
                    String productSubCategory = resultSet.getString("Subcategory");
                    int productStock = resultSet.getInt("Stock");
                    boolean isFeatured = resultSet.getBoolean("Featured");
                    String productImageUrl = resultSet.getString("Image_Url");
                    int productQuantity = resultSet.getInt("Quantity");

                    Product shoppingCartProduct = new Product(productID, productName, productPrice, productCategoryID, productDescription, productSubCategory, productStock, isFeatured, productImageUrl);
                    shoppingCartItem.setProduct(shoppingCartProduct);
                    shoppingCartItem.setQuantity(productQuantity);
                    shoppingCart.add(shoppingCartItem);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
        return shoppingCart;
    }

    /**
     * Inserts a product to user's shopping cart
     * If the product already exists in user's cart, the quantity would increase by 1 instead
     * @param userID the user ID
     * @param productID the product ID
     * @return full updated shopping cart object
     */
    @Override
    public ShoppingCart insertCartItem(int userID, int productID) {

        String insertDataQuery = """
                INSERT INTO shopping_cart (User_ID, Product_ID)
                VALUES (?, ?)
                ON DUPLICATE KEY UPDATE Quantity = Quantity + 1
                """;

        try (Connection connection = getConnection();
             PreparedStatement insertStatement = connection.prepareStatement(insertDataQuery)) {
            insertStatement.setInt(1, userID);
            insertStatement.setInt(2, productID);

            int affectedRows = insertStatement.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Adding shopping cart item failed, no rows affected.");
            }

        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
        return getCartByUserID(userID);
    }

    @Override
    public ShoppingCart updateCart(int userID, int productID, ShoppingCartItem shoppingCartItem) {
        String updateItemQuery = """
                UPDATE shopping_cart
                SET Quantity = ?
                WHERE User_ID = ? AND Product_ID = ?
                """;

        try (Connection connection = getConnection();
             PreparedStatement updateStatement = connection.prepareStatement(updateItemQuery)) {
            updateStatement.setInt(1, shoppingCartItem.getQuantity());
            updateStatement.setInt(2, userID);
            updateStatement.setInt(3, productID);
            updateStatement.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
        return getCartByUserID(userID);
    }

    @Override
    public ShoppingCart emptyCart(int userID) {
        String deleteDataQuery = """
                DELETE FROM shopping_cart
                WHERE User_ID = ?
                """;

        try (Connection connection = getConnection();
             PreparedStatement deleteStatement = connection.prepareStatement(deleteDataQuery)) {
            deleteStatement.setInt(1, userID);
            deleteStatement.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
        return getCartByUserID(userID);
    }
}
