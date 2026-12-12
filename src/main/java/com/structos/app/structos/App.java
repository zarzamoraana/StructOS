package com.structos.app.structos;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.text.Font;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    public static String FUENTE_RAINY_HEARTS = "System";

    public static String FUENTE_GRAPESODA = "System";

    @Override
    public void start(Stage stage) throws IOException {
        Font fuenteGrape = Font.loadFont(
            App.class.getResourceAsStream("/com/structos/app/structos/GrapeSoda.ttf"), 28
    );
    if (fuenteGrape != null) {
        FUENTE_GRAPESODA = fuenteGrape.getFamily();
        System.out.println("Familia GrapeSoda: " + FUENTE_GRAPESODA);
    }

    Font fuenteRainy = Font.loadFont(
            App.class.getResourceAsStream("/com/structos/app/structos/rainyhearts.ttf"), 16
    );
    if (fuenteRainy != null) {
        FUENTE_RAINY_HEARTS = fuenteRainy.getFamily();
    }
        scene = new Scene(loadFXML("SplashView"), 760, 460);
        stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                App.class.getResource("/com/structos/app/structos/" + fxml + ".fxml")
        );
        return fxmlLoader.load();
    }


public static void main(String[] args) {
        launch();
    }

}
