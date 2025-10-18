package org.example.psql_db_app;

    //Класс-контейнер для хранения параметров подключения к базе данных.

public record DbSettings(
        String host,
        int port,
        String dbName,
        String user,
        String password,
        String schema
) {}
