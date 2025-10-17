module org.example.psql_db_app {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.prefs;
    requires java.sql;


    opens org.example.psql_db_app to javafx.fxml;
    exports org.example.psql_db_app;
}