
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCombination;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class App extends Application {

    public void start(Stage primaryStage) throws Exception {
        //Stage stage = new Stage();
        Group root = new Group();
        Scene scene = new Scene(root,Color.BLACK);
        primaryStage.setTitle("Stage Demo");
        Image icon = new Image("Icon.png");
        primaryStage.getIcons().add(icon);
        primaryStage.setHeight(420);
        primaryStage.setWidth(420);
        //primaryStage.setX(200);
        //primaryStage.setY(200);
        primaryStage.setResizable(false);
        primaryStage.setFullScreen(true);
        primaryStage.setFullScreenExitHint("Press q to escape full-screen");
        primaryStage.setFullScreenExitKeyCombination(KeyCombination.valueOf("q"));

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}