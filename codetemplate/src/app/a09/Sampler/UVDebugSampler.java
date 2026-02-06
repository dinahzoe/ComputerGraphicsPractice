package app.a09.Sampler;

import cgg_tools.*;

/**
 * Prozedurale Textur zum Debuggen von UV-Koordinaten
 * Folie 07b Seite 4
 */
public class UVDebugSampler implements Sampler {
    
    @Override
    public Color getColor(Vec2 p) {
        // u im Rotkanal, v im Grünkanal
        // u und v sind zwischen 0 und 1 < direkt als Farbwerte verwenden
        return new Color(p.u(), p.v(), 0.0);
    }
}