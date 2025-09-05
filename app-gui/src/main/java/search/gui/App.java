package search.gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class App extends Application {
    @Override public void start(Stage stage){
        stage.setTitle("RedSearch GUI");
        stage.setScene(new Scene(new Label("Hola RedSearch 👋"), 480, 240));
        stage.show();
    }
    public static void main(String[] args){ launch(args); }
}

