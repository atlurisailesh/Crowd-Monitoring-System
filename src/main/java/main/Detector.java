package main;

import javafx.scene.image.Image;

/**
 * Generic detector interface: takes a JavaFX Image and returns a DetectionResult.
 */
public interface Detector {
    /**
     * Analyze the provided image and return a DetectionResult.
     * @param image JavaFX Image to analyze (may be null)
     * @return DetectionResult describing the analysis (never null)
     */
    DetectionResult detect(Image image);
}