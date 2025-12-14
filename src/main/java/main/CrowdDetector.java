package main;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.paint.Color;

public class CrowdDetector {

    public static String analyzeCrowd(Image image) {
        if (image == null) {
            return "No image loaded.";
        }

        PixelReader pixelReader = image.getPixelReader();
        int width = (int) image.getWidth();
        int height = (int) image.getHeight();

        int darkPixels = 0;
        int totalPixels = width * height;

        // Simple algorithm:
        // More dark pixels → more people (rough estimate)
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color color = pixelReader.getColor(x, y);

                // Count dark pixels
                if (color.getBrightness() < 0.3) {
                    darkPixels++;
                }
            }
        }

        double ratio = (double) darkPixels / totalPixels;

        if (ratio > 0.5) {
            return "Crowd Density: HIGH";
        } else if (ratio > 0.2) {
            return "Crowd Density: MEDIUM";
        } else {
            return "Crowd Density: LOW";
        }
    }
}