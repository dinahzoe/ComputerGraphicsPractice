package app.a09.Sampler;

import cgg_tools.*;

/**
 * Regelmäßiges Raster für Anti-Aliasing
 * Folie 08a Seite 14
 * Folie 08a Seite 32 < Formel (x,y) = (i + (i' + 0.5)/n, j + (j' + 0.5)/m)
 */
public class GridSampler implements Sampler {
    
    private final Sampler sampler;  // Der eigentliche Sampler < z.B. Raytracer
    private final int n;  // Anzahl Samples in x Richtung
    private final int m;  // Anzahl Samples in y Richtung
    
    public GridSampler(Sampler sampler, int n, int m) {
        this.sampler = sampler;
        this.n = n;
        this.m = m;
    }
    
    public GridSampler(Sampler sampler, int samplesPerAxis) {
        this(sampler, samplesPerAxis, samplesPerAxis);
    }
    
    // Folie 08a Seite 36
    @Override
    public Color getColor(Vec2 p) {
        Color sum = Color.black;
        
        for (int ii = 0; ii < n; ii++) {
            for (int jj = 0; jj < m; jj++) {
                
                // Berechne Position eines kleinen Unter Pixels
                Vec2 xy = new Vec2(
                    p.x() + (ii + 0.5) / n,   // kleine Verschiebung in x Richtung
                    p.y() + (jj + 0.5) / m    // kleine Verschiebung in y Richtung
                );
                
                // Farbe an diesem Sample Punkt abfragen und dazuholen
                sum = Color.add(sum, sampler.getColor(xy));
            }
        }
        
        // Teilen durch Gesamtanzahl der Samples (n * m) < Durchschnitt aus allen Farben bilden
        return Color.divide(sum, n * m);
    }
}