package org.example.psql_db_app;

import java.sql.*;

public class DatabaseManager {

     //Перечисление для результатов проверки подключения.

    public enum ValidationResult {
        SUCCESS,
        CONNECTION_FAILED,
        SCHEMA_NOT_FOUND
    }


      //Проверяет и подключение к БД, и существование указанной схемы.

    public static ValidationResult checkConnectionAndSchema(DbSettings settings) {
        String url = "jdbc:postgresql://" + settings.host() + ":"
                + settings.port() + "/" + settings.dbName();

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Ошибка: Драйвер PostgreSQL не найден!");
            return ValidationResult.CONNECTION_FAILED;
        }

        try (Connection conn = DriverManager.getConnection(url, settings.user(), settings.password())) {
            // Шаг 1: Подключение успешно. Теперь проверяем схему.
            if (checkSchemaExists(conn, settings.schema())) {
                return ValidationResult.SUCCESS;
            } else {
                // Подключились, но схему не нашли
                return ValidationResult.SCHEMA_NOT_FOUND;
            }
        } catch (SQLException e) {
            // Шаг 0: Не удалось даже подключиться
            System.err.println("Ошибка подключения к БД: " + e.getMessage());
            return ValidationResult.CONNECTION_FAILED;
        }
    }

    //Вспомогательный метод для проверки существования схемы в БД.

    private static boolean checkSchemaExists(Connection conn, String schemaName) throws SQLException {
        // Стандартный SQL-запрос для проверки схемы
        String query = "SELECT 1 FROM information_schema.schemata WHERE schema_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, schemaName);
            try (ResultSet rs = ps.executeQuery()) {
                // Если rs.next() вернул true, значит, запись найдена (схема существует)
                return rs.next();
            }
        }
    }
}