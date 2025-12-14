package main;

import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.paint.Color;

public class LocalDetector implements Detector {

    // You can adjust this threshold for overcrowding
    private static final double OVERCROWD_THRESHOLD = 0.25; // 25% of image dark = many people

    @Override
    public DetectionResult detect(Image image) {
        if (image == null) {
            return new DetectionResult(0, -1, "No image loaded.");
        }

        PixelReader pixelReader = image.getPixelReader();
        int width = (int) image.getWidth();
        int height = (int) image.getHeight();

        int darkPixels = 0;
        long totalPixels = (long) width * height;

        // Sample every 2 pixels
        for (int y = 0; y < height; y += 2) {
            for (int x = 0; x < width; x += 2) {
                Color c = pixelReader.getColor(x, y);

                // Dark pixel → likely a person or a shadow of a person
                if (c.getBrightness() < 0.35) {
                    darkPixels++;
                }
            }
        }

        double sampleFactor = 4.0; // because we skip 2 pixels
        double darkRatio = (darkPixels * sampleFactor) / totalPixels;

        String msg;

        if (darkRatio > OVERCROWD_THRESHOLD) {
            msg = "⚠️ OVERCROWDED! Please alert authorities.";
        } else {
            msg = "🟢 Crowd Normal. No risk.";
        }

        return new DetectionResult(
                (int) (darkRatio * 100),  // just percentage for debugging
                darkRatio,
                msg
        );
    }
}