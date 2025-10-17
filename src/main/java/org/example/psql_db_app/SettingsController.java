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

    private final SettingsService settingsService = new SettingsService();

    // Флаг успешного сохранения для MainApplication.
    private boolean saveSuccessful = false;

    // Ссылка на главный класс MainApplication.
    private MainApplication mainApp;

    // Заполняет поля текущими настройками при загрузке.
    @FXML
    public void initialize() {
        DbSettings settings = settingsService.loadSettings();
        hostField.setText(settings.host());
        portField.setText(String.valueOf(settings.port()));
        dbNameField.setText(settings.dbName());
        userField.setText(settings.user());
        passwordField.setText(settings.password());
    }

    // Получает ссылку на главный класс приложения.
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
                    passwordField.getText()
            );

            // 1. Проверяем подключение
            if (DatabaseManager.checkConnection(newSettings)) {
                // 2. Сохраняем, если успешно
                settingsService.saveSettings(newSettings);
                saveSuccessful = true;
                showAlert(Alert.AlertType.INFORMATION, "Успех", "Настройки сохранены. Подключение проверено.");

                // 3. Закрываем окно
                closeWindow();

                // 4. Показываем главный экран (если он еще не показан)
                if (mainApp != null) {
                    mainApp.showMainWindow();
                }

            } else {
                // Ошибка: уведомляем пользователя
                showAlert(Alert.AlertType.ERROR, "Ошибка подключения", "Не удалось подключиться к БД с этими параметрами. Проверьте верность данных.");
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