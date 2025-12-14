package main;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;

import java.io.File;

public class AppUI extends Application {

    private final AppController controller = new AppController();
    private ImageView imageView;
    private Label resultLabel;

    @Override
    public void start(Stage stage) {
        stage.setTitle("Crowd Monitor");

        Button loadButton = new Button("Load Image");
        imageView = new ImageView();
        resultLabel = new Label("Select an image to begin...");

        loadButton.setOnAction(e -> chooseImage(stage));

        VBox root = new VBox(10, loadButton, imageView, resultLabel);
        root.setStyle("-fx-padding: 15; -fx-font-size: 14;");

        Scene scene = new Scene(root, 600, 600);
        stage.setScene(scene);
        stage.show();
    }

    private void chooseImage(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Image");

        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            controller.loadImage(file.getAbsolutePath());

            Image img = new Image(file.toURI().toString());
            imageView.setImage(img);
            imageView.setFitWidth(400);
            imageView.setPreserveRatio(true);

            DetectionResult result = controller.analyzeImage();
            resultLabel.setText(result.toString());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}