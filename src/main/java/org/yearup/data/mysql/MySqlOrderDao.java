package org.yearup.data.mysql;

import org.springframework.stereotype.Component;
import org.yearup.data.OrderDAO;
import org.yearup.models.*;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDateTime;

@Component
public class MySqlOrderDao extends MySqlDaoBase implements OrderDAO {

    public MySqlOrderDao(DataSource dataSource) {
        super(dataSource);
    }

    @Override
    public Order addOrder(Order order) {
        String insertDataQuery = """
                INSERT INTO orders (User_ID, Date, Address, City, State, ZIP)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = getConnection();
             PreparedStatement insertStatement = connection.prepareStatement(insertDataQuery, PreparedStatement.RETURN_GENERATED_KEYS)) {
            insertStatement.setInt(1, order.getUserId());
            insertStatement.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            insertStatement.setString(3, order.getAddress());
            insertStatement.setString(4, order.getCity());
            insertStatement.setString(5, order.getState());
            insertStatement.setString(6, order.getZip());

            int affectedRows = insertStatement.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating order failed, no rows affected.");
            }

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = insertStatement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int generatedID = generatedKeys.getInt(1);
                        order.setOrderId(generatedID);
                    } else {
                        throw new SQLException("Creating order failed, no ID obtained.");
                    }
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
        return order;
    }

    public void insertOrderItems(int orderID, ShoppingCart shoppingCart) {
        String insertDataQuery = """
                INSERT INTO order_line_items (Order_ID, Product_ID, Sales_Price, Quantity, Discount)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = getConnection();
             PreparedStatement insertStatement = connection.prepareStatement(insertDataQuery)) {

            for (ShoppingCartItem shoppingCartItem : shoppingCart.getItems().values()) {
                insertStatement.setInt(1, orderID);
                insertStatement.setInt(2, shoppingCartItem.getProductId());
                insertStatement.setBigDecimal(3, shoppingCartItem.getLineTotal());
                insertStatement.setInt(4, shoppingCartItem.getQuantity());
                insertStatement.setBigDecimal(5, shoppingCartItem.getDiscountPercent());

                int affectedRows = insertStatement.executeUpdate();

                if (affectedRows == 0) {
                    throw new SQLException("Creating order line item failed, no rows affected.");
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
    }
}
