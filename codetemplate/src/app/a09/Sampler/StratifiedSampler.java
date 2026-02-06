package app.a09.Sampler;

import cgg_tools.*;

// Stratified Sampling < Abtastpunkte mit Zufall < Folie 08a Seite 23

public class StratifiedSampler implements Sampler {
    
    private final Sampler sampler;  // Der eigentliche Sampler < z.B. Raytracer
    private final int n;  // Anzahl Samples in x Richtung
    private final int m;  // Anzahl Samples in y Richtung
    
    public StratifiedSampler(Sampler sampler, int n, int m) {
        this.sampler = sampler;
        this.n = n;
        this.m = m;
    }
    
    public StratifiedSampler(Sampler sampler, int samplesPerAxis) {
        this(sampler, samplesPerAxis, samplesPerAxis);
    }
    
    @Override
    public Color getColor(Vec2 p) {

        Color sum = Color.black;
        
        // Folie 08a Seite 32 < Doppelte Schleife 
        for (int ii = 0; ii < n; ii++) {
            for (int jj = 0; jj < m; jj++) {
                
                // Zufälliger Offset innerhalb jeder Zelle des Rasters
                double randomX = RandomUtil.random();  // Zufallszahl zwischen 0 und 1
                double randomY = RandomUtil.random();
                
                // Jede Zelle wird einmal getroffen, aber an zufälliger Position
                Vec2 xy = new Vec2(
                    p.x() + (ii + randomX) / n,  // x-Koordinate mit Zufall
                    p.y() + (jj + randomY) / m   // y-Koordinate mit Zufall
                );
                
                 // Farbe an diesem Sample Punkt abfragen und dazuholen
                sum = Color.add(sum, sampler.getColor(xy));
            }
        }
        
        // Teilen durch Gesamtanzahl der Samples (n * m) < Durchschnitt aus allen Farben bilden
        return Color.divide(sum, n * m);
    }
}