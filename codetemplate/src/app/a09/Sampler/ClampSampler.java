package app.a09.Sampler;

import cgg_tools.*;

public class ClampSampler implements Sampler {
    
    private final Sampler sampler;      // eigentlicher Sampler
    private final Color borderColor;    // Randfarbe außerhalb [0,1]
    
   
    public ClampSampler(Sampler sampler, Color borderColor) {
        this.sampler = sampler;
        this.borderColor = borderColor;
    }
    
    @Override
    public Color getColor(Vec2 uv) {
        double u = uv.u();
        double v = uv.v();
        
        // Prüfen ob außerhalb des Bereichs [0, 1]
        if (u < 0.0 || u > 1.0 || v < 0.0 || v > 1.0) {
            return borderColor; // außerhalb < Randfarbe zurückgeben
        }
        
        // innerhalb [0,1] < normalen Sampler aufrufen
        return sampler.getColor(uv);
    }
}