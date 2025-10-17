package org.example.psql_db_app;

import javafx.fxml.FXML;

public class MainController {

    // Ссылка на главный класс для вызова окна настроек
    private MainApplication mainApp;

    // MainApplication будет вызывать этот метод
    public void setMainApp(MainApplication mainApp) {
        this.mainApp = mainApp;
    }

    /**
     * Вызывается при нажатии на кнопку "Параметры".
     */
    @FXML
    private void handleOpenSettings() {
        if (mainApp != null) {
            // Просим главный класс показать окно настроек
            mainApp.showSettingsWindow(false);
        }
    }
}
