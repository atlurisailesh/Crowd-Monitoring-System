package main;

import javafx.scene.image.Image;

public class AppController {

    private Image loadedImage;
    private final Detector detector;

    public AppController() {
        this.detector = new LocalDetector();  // using your local detector
    }

    // Load image into memory
    public void loadImage(String path) {
        this.loadedImage = ImageProcessor.loadImage(path);
        if (loadedImage == null) {
            System.out.println("Failed to load image.");
        } else {
            System.out.println("Image loaded successfully.");
        }
    }

    // Run the detection
    public DetectionResult analyzeImage() {
        if (loadedImage == null) {
            return new DetectionResult(0, -1, "No image loaded.");
        }
        return detector.detect(loadedImage);
    }

}