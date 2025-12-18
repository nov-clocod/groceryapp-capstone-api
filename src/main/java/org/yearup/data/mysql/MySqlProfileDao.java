package org.yearup.data.mysql;

import org.springframework.stereotype.Component;
import org.yearup.models.Profile;
import org.yearup.data.ProfileDao;

import javax.sql.DataSource;
import java.sql.*;

/**
 * Profile DAO (Data Access Object) class manages all data access to profiles table in database
 */
@Component
public class MySqlProfileDao extends MySqlDaoBase implements ProfileDao {

    public MySqlProfileDao(DataSource dataSource)
    {
        super(dataSource);
    }

    @Override
    public Profile create(Profile profile) {
        String sql = "INSERT INTO profiles (user_id, first_name, last_name, phone, email, address, city, state, zip) " +
                " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try(Connection connection = getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setInt(1, profile.getUserId());
            ps.setString(2, profile.getFirstName());
            ps.setString(3, profile.getLastName());
            ps.setString(4, profile.getPhone());
            ps.setString(5, profile.getEmail());
            ps.setString(6, profile.getAddress());
            ps.setString(7, profile.getCity());
            ps.setString(8, profile.getState());
            ps.setString(9, profile.getZip());

            ps.executeUpdate();

            return profile;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Profile getByUserID(int userID) {
        Profile profile = null;

        String getQuery = """
                SELECT *
                FROM profiles
                WHERE User_ID = ?
                """;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(getQuery)
        ) {
            preparedStatement.setInt(1, userID);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    String firstName = resultSet.getString("First_Name");
                    String lastName = resultSet.getString("Last_Name");
                    String phoneNumber = resultSet.getString("Phone");
                    String email = resultSet.getString("Email");
                    String address = resultSet.getString("Address");
                    String city = resultSet.getString("City");
                    String state = resultSet.getString("State");
                    String zip = resultSet.getString("ZIP");

                    profile = new Profile(userID, firstName, lastName, phoneNumber, email, address, city, state, zip);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
        return profile;
    }

    @Override
    public Profile updateProfile(int userID, Profile profile) {
        String updateQuery = """
                UPDATE profiles
                SET First_Name = ?, Last_Name = ?, Phone = ?, Email = ?, Address = ?, City = ?, State = ?, ZIP = ?
                WHERE User_ID = ?
                """;

        try (Connection connection = getConnection();
             PreparedStatement updateStatement = connection.prepareStatement(updateQuery)) {
            updateStatement.setString(1, profile.getFirstName());
            updateStatement.setString(2, profile.getLastName());
            updateStatement.setString(3, profile.getPhone());
            updateStatement.setString(4, profile.getEmail());
            updateStatement.setString(5, profile.getAddress());
            updateStatement.setString(6, profile.getCity());
            updateStatement.setString(7, profile.getState());
            updateStatement.setString(8, profile.getZip());
            updateStatement.setInt(9, userID);
            updateStatement.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error occurred");
            System.out.println(ex.getErrorCode());
        }
        return getByUserID(userID);
    }

}
