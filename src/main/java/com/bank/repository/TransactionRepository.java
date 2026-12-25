package com.bank.repository;


import com.bank.model.Transaction;
import com.bank.model.BankAccount;
import com.bank.model.TransactionType;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionRepository {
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

    // CREATE
    public void save(Transaction transaction, long bankAccountId) {
        String sql = "INSERT INTO transactions " +
                "(amount, type, description, bank_account_id) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setBigDecimal(1, transaction.getAmount());
            preparedStatement.setString(2, transaction.getType().name());
            preparedStatement.setString(3, transaction.getDescription());
            preparedStatement.setLong(4, bankAccountId);

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ
    public List<Transaction> findByBankAccountId(long bankAccountId) {
        List<Transaction> transactions = new ArrayList<>();

        String sql = "SELECT * FROM transactions WHERE bank_account_id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setLong(1, bankAccountId);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Transaction transaction = new Transaction(
                        resultSet.getLong("id"),
                        resultSet.getBigDecimal("amount"),
                        com.bank.model.TransactionType.valueOf(
                                resultSet.getString("type")
                        ),
                        resultSet.getString("description")
                );

                transactions.add(transaction);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return transactions;
    }

    // DELETE
    public void deleteById(long id) {
        String sql = "DELETE FROM transactions WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}

