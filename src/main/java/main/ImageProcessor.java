package main;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.Image;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ImageProcessor {

    public static Image loadImage(String path) {
        try {
            BufferedImage bufferedImage = ImageIO.read(new File(path));
            return SwingFXUtils.toFXImage(bufferedImage, null);
        } catch (IOException e) {
            System.out.println("Error loading image: " + e.getMessage());
            return null;
        }
    }
}