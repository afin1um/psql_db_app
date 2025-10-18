package org.example.psql_db_app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.psql_db_app.DatabaseManager.ValidationResult; // Этот импорт уже был у тебя

import java.io.IOException;

public class MainApplication extends Application {

    private Stage primaryStage;
    private final SettingsService settingsService = new SettingsService();

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        checkSettingsAndLaunch();
    }

    // Проверяет ДБ и схему при старте: Успех -> главный экран, Провал -> настройки.
    private void checkSettingsAndLaunch() {
        DbSettings settings = settingsService.loadSettings();
        if (DatabaseManager.checkConnectionAndSchema(settings) == ValidationResult.SUCCESS) {
            showMainWindow();
        } else {
            // При любой ошибке (нет подключения ИЛИ нет схемы) показываем настройки
            showSettingsWindow(true); // true = первичная настройка
        }
    }

    // Показывает главный экран (main-view.fxml)
    public void showMainWindow() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("main-view.fxml"));
            Parent root = fxmlLoader.load();

            MainController controller = fxmlLoader.getController();
            controller.setMainApp(this);

            primaryStage.setTitle("Главная");
            primaryStage.setScene(new Scene(root, 600, 400));
            primaryStage.show();
            primaryStage.centerOnScreen();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Показывает окно настроек (settings-view.fxml).
    // @param isInitialSetup: true = при старте (в главном окне), false = из меню (модально).
    public void showSettingsWindow(boolean isInitialSetup) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("settings-view.fxml"));
            Parent root = fxmlLoader.load();

            SettingsController controller = fxmlLoader.getController();
            controller.setMainApp(this);

            if (isInitialSetup) {
                // 1. Показ в основном окне
                primaryStage.setTitle("Настройка подключения к БД");
                primaryStage.setScene(new Scene(root));
                primaryStage.show();
                primaryStage.centerOnScreen();
            } else {
                // 2. Показ как модальное окно
                Stage modalStage = new Stage();
                modalStage.setTitle("Параметры");
                modalStage.initModality(Modality.WINDOW_MODAL);
                modalStage.initOwner(primaryStage);
                modalStage.setScene(new Scene(root));
                modalStage.showAndWait();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}