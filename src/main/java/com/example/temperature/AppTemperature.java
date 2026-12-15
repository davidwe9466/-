package com.example.temperature;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Locale;
import javax.imageio.ImageIO;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.nio.file.Path;

/** JavaFX user interface for the temperature converter. */
public class AppTemperature extends Application {
    @Override
    public void start(Stage stage) {
        Label eyebrow = new Label("TEMPERATURE  /  CONVERTER");
        eyebrow.getStyleClass().add("eyebrow");

        Label title = new Label("溫度換算");
        title.getStyleClass().add("title");
        Label subtitle = new Label("攝氏換華氏，溫度感受一看就懂。");
        subtitle.getStyleClass().add("subtitle");

        TextField celsiusInput = new TextField();
        celsiusInput.setPromptText("例如 25");
        celsiusInput.setAccessibleText("攝氏溫度數字");

        Label inputLabel = new Label("攝氏溫度");
        inputLabel.getStyleClass().add("field-label");
        Label unit = new Label("°C");
        unit.getStyleClass().add("unit");

        Label resultLabel = new Label("輸入溫度後按下按鈕");
        resultLabel.getStyleClass().add("result-value");
        resultLabel.setWrapText(true);
        Label suggestionLabel = new Label("結果與提醒會顯示在這裡。 ");
        suggestionLabel.getStyleClass().add("suggestion");
        suggestionLabel.setWrapText(true);

        Button convertButton = new Button("換算溫度  →");
        convertButton.getStyleClass().add("primary-button");
        convertButton.setMaxWidth(Double.MAX_VALUE);
        convertButton.setDefaultButton(true);

        Temperature temperature = new Temperature();
        boolean captureScreenshot = getParameters().getRaw().contains("--capture-screenshot");
        convertButton.setOnAction(event -> {
            try {
                double celsius = Double.parseDouble(celsiusInput.getText().trim());
                temperature.setCelsius(celsius);
                resultLabel.setText(String.format(Locale.US, "%.1f °F", temperature.toFahrenheit()));
                suggestionLabel.setText(temperature.suggest());
                resultLabel.getStyleClass().remove("error-message");
                resultLabel.getStyleClass().add("result-value");
            } catch (NumberFormatException exception) {
                resultLabel.setText("請輸入數字！");
                suggestionLabel.setText("例如輸入 25，再按下換算按鈕。 ");
                resultLabel.getStyleClass().remove("result-value");
                if (!resultLabel.getStyleClass().contains("error-message")) {
                    resultLabel.getStyleClass().add("error-message");
                }
            }
        });

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(12);
        form.setAlignment(Pos.CENTER_LEFT);
        form.add(inputLabel, 0, 0, 2, 1);
        form.add(celsiusInput, 0, 1);
        form.add(unit, 1, 1);
        GridPane.setHgrow(celsiusInput, javafx.scene.layout.Priority.ALWAYS);

        VBox resultCard = new VBox(8, new Label("換算結果"), resultLabel, suggestionLabel);
        resultCard.getStyleClass().add("result-card");

        VBox content = new VBox(20, eyebrow, title, subtitle, form, convertButton, resultCard);
        content.getStyleClass().add("content-card");
        content.setMaxWidth(460);

        GridPane root = new GridPane();
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(32));
        root.getStyleClass().add("page");
        root.add(content, 0, 0);

        Scene scene = new Scene(root, 760, 580);
        scene.getStylesheets().add(getClass().getResource("/com/example/temperature/style.css").toExternalForm());
        stage.setTitle("溫度換算 | Temperature Converter");
        stage.setMinWidth(600);
        stage.setMinHeight(500);
        stage.setScene(scene);
        if (captureScreenshot) {
            root.setFocusTraversable(true);
            celsiusInput.setText("25");
            temperature.setCelsius(25.0);
            resultLabel.setText(String.format(Locale.US, "%.1f °F", temperature.toFahrenheit()));
            suggestionLabel.setText(temperature.suggest());
        }
        stage.show();
        if (captureScreenshot) {
            Platform.runLater(() -> {
                root.requestFocus();
                saveScreenshot(scene);
            });
        }
    }

    private void saveScreenshot(Scene scene) {
        WritableImage snapshot = scene.snapshot(null);
        int width = (int) snapshot.getWidth();
        int height = (int) snapshot.getHeight();
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        PixelReader pixels = snapshot.getPixelReader();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                image.setRGB(x, y, pixels.getArgb(x, y));
            }
        }
        try {
            ImageIO.write(image, "png", Path.of("screenshot.png").toFile());
            System.out.println("Screenshot saved to screenshot.png");
        } catch (IOException exception) {
            System.err.println("Could not save screenshot: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
