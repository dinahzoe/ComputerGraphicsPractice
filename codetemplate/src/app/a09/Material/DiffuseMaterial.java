package app.a09.Material;

import app.a09.Hit;
import cgg_tools.*;

/**
 * Keine lokale Beleuchtung, nur Reflexion von Licht aus der Szene
 */

public class DiffuseMaterial implements Material {

    // Folie 09b Seite 22
    private final Sampler albedo; // Reflektivität wie k_diffuse bei Phong < Folie 09b Seite 27

    public DiffuseMaterial(Sampler albedo) {
        this.albedo = albedo;
    }

    @Override
    public boolean does_reflection() {
        return true; // Diffuses Material reflektiert
    }

    // teilweise auch direkte Beleuchtung 
    @Override
    public boolean does_direct_lighting() {
        return true;
    }

    // Erzeugt zufällige Reflexionsrichtung < Folie 09b Seite 25-26
    @Override
    public Vec3 generate_reflection_direction(Hit hit, Vec3 to_viewer) {
        Vec3 normal = hit.normal();

        // Zufallsvektor in Einheitskugel erzeugen
        Vec3 random;
        do {
            random = new Vec3(
                    2.0 * Math.random() - 1.0,
                    2.0 * Math.random() - 1.0,
                    2.0 * Math.random() - 1.0);
        } while (Vec3.length(random) > 1.0); // Wiederholung bis Vektor in Kugel liegt

        // Folie 09b Seite 26
        // direction = n + r
        Vec3 direction = Vec3.add(normal, random);

        return Vec3.normalize(direction);

    }

    // Berechnet reflektiertes Licht < Folie 09b Seite 27
    @Override
    public Color shade(Hit hit, Vec3 to_viewer, Vec3 to_light, Color incoming_light) {
        Color albedo_color = albedo.getColor(hit.uv());
        return Color.multiply(albedo_color, incoming_light);
    }
}