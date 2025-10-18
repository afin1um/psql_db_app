package org.example.psql_db_app;

import java.util.prefs.Preferences;

public class SettingsService {

    private final Preferences prefs;

    // Данные по умолчанию
    private static final String DEFAULT_HOST = "2.nntc.nnov.ru";
    private static final int DEFAULT_PORT = 6543;
    private static final String DEFAULT_DB = "arkhipova_n";
    private static final String DEFAULT_USER = "arkhipova_n";
    private static final String DEFAULT_PASS = "cheeY7ho";
    private static final String DEFAULT_SCHEMA = "public";

    // Ключи для хранения
    private static final String KEY_HOST = "db_host";
    private static final String KEY_PORT = "db_port";
    private static final String KEY_DB_NAME = "db_name";
    private static final String KEY_USER = "db_user";
    private static final String KEY_PASS = "db_pass";
    private static final String KEY_SCHEMA = "db_schema";

    public SettingsService() {
        this.prefs = Preferences.userNodeForPackage(SettingsService.class);
    }

    //Загружает настройки. Если настроек нет, использует данные из ТЗ.
    public DbSettings loadSettings() {
        String host = prefs.get(KEY_HOST, DEFAULT_HOST);
        int port = prefs.getInt(KEY_PORT, DEFAULT_PORT);
        String dbName = prefs.get(KEY_DB_NAME, DEFAULT_DB);
        String user = prefs.get(KEY_USER, DEFAULT_USER);
        String pass = prefs.get(KEY_PASS, DEFAULT_PASS);
        String schema = prefs.get(KEY_SCHEMA, DEFAULT_SCHEMA);

        return new DbSettings(host, port, dbName, user, pass, schema);
    }

     //Сохраняет настройки.

    public void saveSettings(DbSettings settings) {
        prefs.put(KEY_HOST, settings.host());
        prefs.putInt(KEY_PORT, settings.port());
        prefs.put(KEY_DB_NAME, settings.dbName());
        prefs.put(KEY_USER, settings.user());
        prefs.put(KEY_PASS, settings.password());
        prefs.put(KEY_SCHEMA, settings.schema());
    }
}