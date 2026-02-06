package app;

import cgg_tools.*;

// Diese Klasse erzeugt und verwaltet ein Bild
public class Image {
    private int width; // Breite des Bildes
    private int height; // Höhe des Bildes
    private double[] data; // Speichert die Farben für jedes Pixel (RGB)

    // Konstruktor: legt Breite und Höhe fest und erstellt das Farb-Array
    public Image(int width, int height) {
        this.width = width;
        this.height = height;
        this.data = new double[width * height * 3]; // 3 Werte pro Pixel: R, G, B
    }

    // Setzt die Farbe für ein bestimmtes Pixel <  2D in 1D umrechnen
    // Allgemein gilt, siehe Folie, dass ein 1D-Array ist einfacher und schneller in Java als ein 2D-Array
    public void setPixel(int i, int j, Color color) {
        if (i >= 0 && i < width && j >= 0 && j < height) { // Prüft, ob Pixel im Bild liegt
            int k = 3 * ((j * width) + i); // Rechnet aus, wo die Pixelwerte im Array stehen
            data[k] = color.r(); // Rot
            data[k + 1] = color.g(); // Grün
            data[k + 2] = color.b(); // Blau
        }
    }

    // Geht über alle Pixel und fragt den Sampler nach der Farbe
    public void sample(Sampler sampler) {
        for (int i = 0; i != width; i++) { // Schleife über alle Spalten (x-Richtung)
            for (int j = 0; j != height; j++) { // Schleife über alle Zeilen (y-Richtung)
                Color c = sampler.getColor(new Vec2(i, j)); // Fragt nach Farbe an Position (i,j)
                setPixel(i, j, c); // Setzt die Farbe für diesen Pixel
            }
        }
    }

    // Speichert das Bild als PNG Datei
    public void writePNG(String filename) {
        ImageWriter.writePNG(filename, data, width, height); // Nutzt ImageWriter zum Speichern
    }
}