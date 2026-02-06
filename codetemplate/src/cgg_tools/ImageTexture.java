package cgg_tools;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class ImageTexture implements Sampler {

    private BufferedImage image;
    public final int width;
    public final int height;
    private final double componentScale;
    private final int components;

    /**
     * Constructs an ImageTexture from an image file.
     *
     * @param filename The path to the image file to load
     * @throws RuntimeException if the image cannot be read or is invalid
     */
    public ImageTexture(String filename) {
        this(filename, true); // Standard: MIT Gamma-Korrektur
    }

    /**
     * Konstruktor mit wählbarer Gamma-Korrektur
     * 
     * @param filename     The path to the image file to load
     * @param gammaCorrect true = mit Gamma-Korrektur, false = ohne
     */
    public ImageTexture(String filename, boolean gammaCorrect) {
        try {
            image = ImageIO.read(new File(filename));
        } catch (IOException e) {
            System.err.println("Cannot read image from: " + filename);
            System.exit(1);
        }

        if (image == null) {
            System.err.println("Error reading image from: " + filename);
            System.exit(1);
        }

        width = image.getWidth();
        height = image.getHeight();
        components = image.getRaster().getNumBands();

        System.out.format(
                "texture: %s: %dx%d, components: %d\n",
                filename,
                width,
                height,
                components);

        switch (image.getSampleModel().getDataType()) {
            case DataBuffer.TYPE_BYTE:
                componentScale = 255;
                break;
            case DataBuffer.TYPE_USHORT:
                componentScale = 65535;
                break;
            default:
                componentScale = 1;
                break;
        }

        
        if (gammaCorrect) {
            correctGamma();
        }
    }

    private void correctGamma() {
        double gamma = 2.2;
        double[] pixelBuffer = new double[4];
        // Folie 08b Seite 27 < 2.2

        // Folie 08b Seite 32
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                // pixel auslesen
                image.getRaster().getPixel(x, y, pixelBuffer);

                // auf [0..1] normalisieren < für korrekte Gamma-Berechnung
                pixelBuffer[0] /= componentScale;
                pixelBuffer[1] /= componentScale;
                pixelBuffer[2] /= componentScale;

                // Gamma-Korrektur anwenden < hell/dunkel anpassen
                pixelBuffer[0] = Math.pow(pixelBuffer[0], gamma);
                pixelBuffer[1] = Math.pow(pixelBuffer[1], gamma);
                pixelBuffer[2] = Math.pow(pixelBuffer[2], gamma);

                // Werte wieder zurück auf [0…componentScale] skalieren als zurück auf Original-Skala
                pixelBuffer[0] *= componentScale;
                pixelBuffer[1] *= componentScale;
                pixelBuffer[2] *= componentScale;

                // Pixel zurückschreiben ins Bild
                image.getRaster().setPixel(x, y, pixelBuffer);
            }
        }
    }

    public Color getColor(Vec2 at) {
        // if (u < 0 || u > 1 || v < 0 || v > 1)
        // return black;

        double u = at.u();
        double v = 1.0 - at.v();
        int x = (int) ((u - Math.floor(u)) * width);
        int y = (int) ((v - Math.floor(v)) * height);

        double[] pixelBuffer = new double[4];
        image.getRaster().getPixel(x, y, pixelBuffer);
        Color color = new Color(pixelBuffer[0], pixelBuffer[1], pixelBuffer[2]);
        return Color.divide(color, componentScale);
    }
}