package org.yearup.data.mysql;

import org.springframework.stereotype.Component;
import org.yearup.data.CategoryDao;
import org.yearup.models.Category;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class MySqlCategoryDao extends MySqlDaoBase implements CategoryDao {

    public MySqlCategoryDao(DataSource dataSource) {
        super(dataSource);
    }

    @Override
    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();

        String getAllQuery = """
                SELECT Category_ID, Name, Description
                FROM categories
                """;

        try (Connection connection = getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(getAllQuery);
             ResultSet resultSet = selectStatement.executeQuery()) {
            while (resultSet.next()) {
                Category category = mapRow(resultSet);
                categories.add(category);
            }
        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
        return categories;
    }

    @Override
    public Category getById(int categoryId) {
        Category category = null;

        String getByIDQuery = """
                SELECT *
                FROM categories
                WHERE Category_ID = ?
                """;

        try (Connection connection = getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(getByIDQuery)) {
            selectStatement.setInt(1, categoryId);
            try (ResultSet resultSet = selectStatement.executeQuery()) {
                if (resultSet.next()) {
                    return mapRow(resultSet);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
        return category;
    }

    @Override
    public Category create(Category category) {
        String insertDataQuery = """
                INSERT INTO categories (Name, Description)
                VALUES (?, ?)
                """;

        try (Connection connection = getConnection();
             PreparedStatement insertStatement = connection.prepareStatement(insertDataQuery, Statement.RETURN_GENERATED_KEYS)) {
            insertStatement.setString(1, category.getName());
            insertStatement.setString(2, category.getDescription());

            int affectedRows = insertStatement.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating category failed, no rows affected.");
            }

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = insertStatement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int generatedID = generatedKeys.getInt(1);
                        category.setCategoryId(generatedID);
                    } else {
                        throw new SQLException("Creating category failed, no ID obtained.");
                    }
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
        return category;
    }

    @Override
    public void update(int categoryId, Category category) {
        String updateDataQuery = """
                UPDATE categories
                SET Name = ?, Description = ?
                WHERE Category_ID = ?
                """;

        try (Connection connection = getConnection();
             PreparedStatement updateStatement = connection.prepareStatement(updateDataQuery)) {
            updateStatement.setString(1, category.getName());
            updateStatement.setString(2, category.getDescription());
            updateStatement.setInt(3, categoryId);
            updateStatement.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
    }

    @Override
    public void delete(int categoryId) {
        String deleteDataQuery = """
                DELETE FROM categories
                WHERE Category_ID = ?
                """;

        try (Connection connection = getConnection();
             PreparedStatement deleteStatement = connection.prepareStatement(deleteDataQuery)) {
            deleteStatement.setInt(1, categoryId);
            deleteStatement.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
    }

    private Category mapRow(ResultSet row) throws SQLException {
        int categoryId = row.getInt("category_id");
        String name = row.getString("name");
        String description = row.getString("description");

        Category category = new Category() {{
            setCategoryId(categoryId);
            setName(name);
            setDescription(description);
        }};
        return category;
    }

}
