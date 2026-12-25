package com.bank.repository;

import com.bank.model.Customer;

import java.sql.*;

public class CustomerRepository {

  private final String url = "jdbc:postgresql://localhost:5432/postgres";
  private final String userName = "postgres";
  private final String password = "Parviz2605";

   public Connection getConnection() {
     Connection connection = null;
     try {
            connection = DriverManager.getConnection(url, userName, password);
        } catch (SQLException e) {
     e.printStackTrace();
     }
     return connection;
    }



    public void save(Customer customer) {
       String sql = "INSERT INTO customers (name, surname, email)\n" +
               "VALUES (?, ?, ?)";

       try (Connection connection = getConnection();
       PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
           preparedStatement.setString(1, customer.getName());
           preparedStatement.setString(2, customer.getSurname());
           preparedStatement.setString(3, customer.getEmail());
           preparedStatement.executeUpdate();
           ResultSet resultSet = preparedStatement.getGeneratedKeys();
           if(resultSet.next()) {
               customer.setId(resultSet.getLong(1));
           }
       } catch (SQLException e) {
           e.printStackTrace();
       }
    }

    public Customer findById(Long id) {
        String sql = "SELECT * FROM customers WHERE id = ?";
        try (Connection connection = getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                Customer customer = new Customer(
                        resultSet.getString("name"),
                        resultSet.getString("surname"),
                        resultSet.getString("email")
                );
                return customer;
            }
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }

    }

    public void update(Customer customer, Long id) {
       String sql = "UPDATE customers SET name = ?, surname = ?, email = ? WHERE id = ?";
       try (Connection connection = getConnection();
       PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
           preparedStatement.setString(1, "Nubar");
           preparedStatement.setString(2, "Mammadova");
           preparedStatement.setString(3, "nubar@mail.com");
           preparedStatement.setLong(4, 1L);
           preparedStatement.executeUpdate();
       } catch (SQLException e) {
           e.printStackTrace();

       }
    }

    public void deleteById(Long id) {
       String sql = "DELETE FROM customers WHERE id = ?";
       try(Connection connection = getConnection();
       PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
           preparedStatement.setLong(1, 1L);
           preparedStatement.executeUpdate();
       } catch (SQLException e) {
           e.printStackTrace();
       }
    }

}
