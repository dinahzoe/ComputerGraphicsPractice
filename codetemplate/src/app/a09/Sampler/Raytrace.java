package app.a09.Sampler;
import cgg_tools.*;
import app.a09.Camera;
import app.a09.Hit;
import app.a09.Ray;
import app.a09.Scene;
import app.a09.Light.Light;
import app.a09.Material.*;

/**
 * Raytracer mit Phongbeleuchtung, Schatten und Spiegelung
 * AG 9 < Rekursiver Raytracer für Spiegel
 * Folie 09a Seite 11-13 + 24
 */
public class Raytrace implements Sampler {

    private final Camera camera;
    private final Scene scene;
    private static final int MAX_TRACE_DEPTH = 10; // Maximale Rekursionstiefe < Folie 09a Seite 13

    // Konstruktor für Phong < Echte Beleuchtung mit Lichtern und Schatten
    public Raytrace(Camera camera, Scene scene) {
        this.camera = camera;
        this.scene = scene;
    }

    // Farbe für Pixel berechnen < Einstiegspunkt
    // Folie 09a Seite 11
    @Override
    public Color getColor(Vec2 pos) {
        // erzeugt Strahl im Weltsystem
        Ray ray = camera.generate_ray(pos);
        return getColor(ray, MAX_TRACE_DEPTH); // Rekursiver Aufruf mit maximaler Tiefe
    }

    // Rekursive Farbberechnung mit trace_depth
    // Folie 09a Seite 12-13 + 24
    private Color getColor(Ray ray, int trace_depth) {
        // Abbruchbedingung < Folie 09a Seite 13
        if (trace_depth == 0) {
            return Color.black;
        }

        // Strahl mit Szene schneiden
        Hit hit = scene.shapes().intersect(ray);

        if (hit == null) {
            return Color.black;
        }

        // Material holen
        Material m = hit.material();

        // Blickrichtung zur Kamera
        Vec3 to_viewer = Vec3.multiply(ray.direction, -1.0);

        // Farbe sammeln
        Color c = Color.black;

        // Ambient-Beleuchtung < Folie 09a Seite 24
        if (m.does_ambient_lighting()) {
            c = Color.add(c, m.ambient(hit, scene.ambient_light()));
        }

        // Direkte Beleuchtung < Folie 09a Seite 24
        if (m.does_direct_lighting()) {
            c = Color.add(c, directLighting(hit, to_viewer));
        }

         // Emission < Folie 09b Seite 18
        if (m.does_emission()) {
            c = Color.add(c, m.emission(hit, to_viewer));
        }

        // Reflexion aus der Szene < Folie 09a Seite 24
        if (m.does_reflection()) {
            c = Color.add(c, reflectionFromScene(hit, to_viewer, trace_depth));
        }

        return c;
    }

    // Direkte Beleuchtung von Lichtquellen berechnen
    // Folie 04c Seite 9-10 + Schatten
    private Color directLighting(Hit hit, Vec3 to_viewer) {
        Color result = Color.black;

        Material m = hit.material();

        // Über alle Lichtquellen iterieren
        for (Light light : scene.lights()) {

            // Richtung zur Lichtquelle < für Phong-Berechnung
            Vec3 to_light = light.to_light(hit.hitpoint());

            // Entfernung zur Lichtquelle < für Schattenstrahl
            double distanz = light.distance(hit.hitpoint());

            // Schattenstrahl erstellen < prüft ob Licht sichtbar ist
            double epsilon = 1e-4; // gegen Shadow Acne
            Ray schattenstrahl = new Ray(
                hit.hitpoint(),  // Start am Trefferpunkt
                to_light,        // Richtung zur Lichtquelle
                epsilon,         // Start leicht versetzt
                distanz          // Ende bei Lichtquelle
            );

            // Ist etwas im Weg zwischen Punkt und Licht?
            Hit blocker = scene.shapes().intersect(schattenstrahl);

            // Lichtbeitrag nur wenn nicht blockiert
            if (blocker == null) {
                Color color = light.color_at(hit.hitpoint());
                result = Color.add(result, m.shade(hit, to_viewer, to_light, color));
            }
        }

        return result;
    }

    // Reflexion von Licht aus der Szene berechnen
    private Color reflectionFromScene(Hit hit, Vec3 to_viewer, int trace_depth) {
        Material m = hit.material();

        // Reflexionsrichtung vom Material berechnen < Folie 09a Seite 19
        Vec3 reflection_dir = m.generate_reflection_direction(hit, to_viewer);

        double epsilon = 1e-4;

        // Sekundärstrahl in Reflexionsrichtung < Folie 09a Seite 6
        Ray reflection_ray = new Ray(
            hit.hitpoint(),
            reflection_dir,
            epsilon,
            Double.POSITIVE_INFINITY
        );

        // Rekursiver Aufruf < Was wird in Reflexionsrichtung gesehen
        Color incoming = getColor(reflection_ray, trace_depth - 1);

        // Material entscheidet wieviel davon reflektiert wird < Folie 09a Seite 20
        // to_light ist hier die Reflexionsrichtung 
        return m.shade(hit, to_viewer, reflection_dir, incoming);
    }
}

// to viewer ständig?


// was ist incoming hier? 

/*
incoming → Licht, das vom Sekundärstrahl zurückkommt, also das, was in Reflexionsrichtung gesehen wird.

to_viewer → Richtung zum Betrachter/Kamera vom Trefferpunkt, damit das Material weiß, wie das Licht auf die Kamera wirkt.
 */