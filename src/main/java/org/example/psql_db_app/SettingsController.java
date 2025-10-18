package org.example.psql_db_app;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class SettingsController {

    @FXML private TextField hostField;
    @FXML private TextField portField;
    @FXML private TextField dbNameField;
    @FXML private TextField userField;
    @FXML private PasswordField passwordField;
    @FXML private TextField schemaField;

    private final SettingsService settingsService = new SettingsService();
    private boolean saveSuccessful = false;
    private MainApplication mainApp;

    @FXML
    public void initialize() {
        DbSettings settings = settingsService.loadSettings();
        hostField.setText(settings.host());
        portField.setText(String.valueOf(settings.port()));
        dbNameField.setText(settings.dbName());
        userField.setText(settings.user());
        passwordField.setText(settings.password());
        schemaField.setText(settings.schema());
    }

    public void setMainApp(MainApplication mainApp) {
        this.mainApp = mainApp;
    }

    public boolean isSaveSuccessful() {
        return saveSuccessful;
    }

    @FXML
    private void onSaveClicked() {
        try {
            int port = Integer.parseInt(portField.getText());
            DbSettings newSettings = new DbSettings(
                    hostField.getText().trim(),
                    port,
                    dbNameField.getText().trim(),
                    userField.getText().trim(),
                    passwordField.getText(),
                    schemaField.getText().trim()
            );


            // Пытаемся подключиться и проверить схему
            DatabaseManager.ValidationResult result = DatabaseManager.checkConnectionAndSchema(newSettings);

            switch (result) {
                case SUCCESS:
                    settingsService.saveSettings(newSettings);
                    saveSuccessful = true;
                    showAlert(Alert.AlertType.INFORMATION, "Успех", "Настройки сохранены. Подключение проверено.");
                    closeWindow();

                    // Говорим главному приложению, что пора показать главный экран
                    if (mainApp != null) {
                        mainApp.showMainWindow();
                    }
                    break;

                case SCHEMA_NOT_FOUND:
                    // Ошибка: схема не найдена
                    showAlert(Alert.AlertType.ERROR, "Ошибка схемы", "Такой схемы не существует! Проверьте, правильно ли ввели название схемы.");
                    break;

                case CONNECTION_FAILED:
                    // Ошибка: не удалось подключиться
                    showAlert(Alert.AlertType.ERROR, "Ошибка подключения", "Не удалось подключиться к БД. Проверьте хост, порт, имя БД, логин и пароль.");
                    break;
            }

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Ошибка ввода", "Порт должен быть числом.");
        }
    }

    private void closeWindow() {
        Stage stage = (Stage) hostField.getScene().getWindow();
        stage.close();
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}