package com.bank.repository;

import com.bank.model.BankAccount;

import java.sql.*;

public class BankAccountRepository {

    private final String url = "jdbc:postgresql://localhost:5432/postgres";
    private final String userName = "postgres";
    private final String password = "Parviz2605";

    public Connection getConnection() {
        try {
            return DriverManager.getConnection(url, userName, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public void save(BankAccount bankAccount) {
        String sql = "INSERT INTO bank_accounts (account_number, balance, customer_id) " +
                "VALUES (?, ?, ?)";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, bankAccount.getAccountNumber());
            preparedStatement.setBigDecimal(2, bankAccount.getBalance());
            preparedStatement.setLong(3, bankAccount.getOwner().getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public BankAccount findById(long id) {
        String sql = "SELECT * FROM bank_accounts WHERE id = ?";
        try(Connection connection = getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()) {
                BankAccount bankAccount = new BankAccount(
                        resultSet.getString("account_number"),
                        resultSet.getBigDecimal("balance"),
                        null
                );
                return bankAccount;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void update(BankAccount bankAccount, long id) {
        String sql = "UPDATE bank_accounts " +
                "SET account_number = ?, balance = ? " +
                "WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, bankAccount.getAccountNumber());
            preparedStatement.setBigDecimal(2, bankAccount.getBalance());
            preparedStatement.setLong(3, id);

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteById(long id) {
        String sql = "DELETE FROM bank_accounts WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setLong(1, id);

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
