package com.structos.app.structos;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class App extends Application {

    public static String FUENTE_GRAPESODA = "System";
    public static String FUENTE_RAINY_HEARTS = "Arial";
    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        Font cargada = Font.loadFont(
                getClass().getResourceAsStream("/com/structos/app/structos/GrapeSoda.ttf"),
                28
        );
        if (cargada != null) {
            FUENTE_GRAPESODA = cargada.getFamily();
        }
        System.out.println("Fuente cargada: " + (cargada != null ? cargada.getFamily() : "NULL"));

        Font rainyCargada = Font.loadFont(
                getClass().getResourceAsStream("/com/structos/app/structos/rainyhearts.ttf"),
                16
        );
        if (rainyCargada != null) {
            FUENTE_RAINY_HEARTS = rainyCargada.getFamily();
        }

        scene = new Scene(loadFXML("SplashView"), 760, 460);

        stage.setTitle("StructOS");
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