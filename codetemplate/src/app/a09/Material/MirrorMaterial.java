package app.a09.Material;

import app.a09.Hit;
import cgg_tools.*;

/**
 * MirrorMaterial < perfekter Spiegel mit Tönung/Abschwächung
 * Folie 09a Seite 28
 */
public class MirrorMaterial implements Material {

    private final Color tint; // Abschwächungsfaktor / Tönung

    public MirrorMaterial(Color tint) {
        this.tint = tint;
    }

    @Override
    public boolean does_reflection() {
        return true; // Spiegel reflektiert
    }

    // Multipliziert einfallendes Licht mit Abschwächungsfaktor/Tönung
    @Override
    public Color shade(Hit hit, Vec3 to_viewer, Vec3 to_light, Color incoming_light) {
        // das einfallende Licht mit tint multiplizieren
        return Color.multiply(tint, incoming_light);
    }

    // Berechnet die perfekte Spiegelreflexionsrichtung
    @Override
    public Vec3 generate_reflection_direction(Hit hit, Vec3 to_viewer) {
        // r = reflect(v, n)
        return Vec3.reflect(to_viewer, hit.normal());
    }
}