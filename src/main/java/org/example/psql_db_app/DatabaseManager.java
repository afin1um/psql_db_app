package org.example.psql_db_app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {

     //Проверяет, можно ли подключиться к БД с указанными настройками.

    public static boolean checkConnection(DbSettings settings) {
        // Формируем URL для PostgreSQL
        String url = "jdbc:postgresql://" + settings.host() + ":"
                + settings.port() + "/" + settings.dbName();

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Ошибка: Драйвер PostgreSQL не найден!");
            return false;
        }

        try (Connection conn = DriverManager.getConnection(url, settings.user(), settings.password())) {
            return conn.isValid(5);
        } catch (SQLException e) {
            System.err.println("Ошибка подключения к БД: " + e.getMessage());
            return false;
        }
    }
}