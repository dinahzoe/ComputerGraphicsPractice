package app.a09;

import cgg_tools.*;
import static cgg_tools.Mat4x4.*;

// Kamera bei AG 5 mit Transformation Unterstützung < kann jetzt positioniert und rotiert werden
public class Camera {

    private final double angle;
    private final int w;
    private final int h;

    // Folie 05c Seite 7
    private final Mat4x4 translation; // kameratransformation < positioniert und rotiert kamera

    // Kamera ohne Transformation < steht bei 0,0,0 und schaut in -z richtung
    public Camera(int w, int h, double angleDeg) {
        this.w = w;
        this.h = h;
        this.angle = Math.toRadians(angleDeg);

        // Folie 05c Seite 2: identity() = einheitsmatrix ohne transformation
        this.translation = identity(); // Ohne kameratransformation
    }

    // Kamera mit Transformation < kann irgendwo positioniert sein
    public Camera(int w, int h, double angleDeg, Mat4x4 view) {
        this.w = w;
        this.h = h;
        this.angle = Math.toRadians(angleDeg);
        this.translation = view; // kameratransformation übernehmen < speichert komplette Kameratransformation,
                                 // damit Kamera später weiß, wo sie ist und in welche Richtung sie schaut
    }

    public Ray generate_ray(Vec2 pos) {
        // Folie 05c Seite 7: Strahl im lokalen Kamera-System berechnen

        // startpunkt < in kamera Koordinaten bei 0,0,0
        Vec3 vector = Vec3.zero; // strahlursprung in kamera-koordinaten

        Vec3 direction = rayDirection(pos.u(), pos.v());

        // Strahl von Kamera-Sicht in Welt-Sicht umwandeln

        // Folie 05c Seite 7+6: multiplyPoint für Ortsvektoren (w=1) < Translation wird angewendet
        Vec3 point = multiplyPoint(translation, vector); // Punkt wird verschoben + rotiert

        // Folie 05c Seite 7+6: multiplyDirection für Richtungsvektoren (w=0) < Translation wird ignoriert
        Vec3 dir = multiplyDirection(translation, direction); // Richtung wird nur rotiert

        return new Ray(point, dir, 0.0, Double.POSITIVE_INFINITY); 
    }

    // berechnet strahlrichtung für pixel 
    private Vec3 rayDirection(double xp, double yp) {
        double aspect = (double) w / (double) h; // seitenverhältnis berechnen < breite/höhe
        double u = (xp + 0.5) / w; // normalisierte x-koordinate < 0 bis 1
        double v = (yp + 0.5) / h; // normalisierte y-koordinate < 0 bis 1

        // pixel in kamera-koordinaten umrechnen < -1 bis 1
        double xd = (2.0 * u - 1.0) * Math.tan(angle / 2.0);
        double yd = -(2.0 * v - 1.0) * Math.tan(angle / 2.0) / aspect;
        double zd = -1.0;

        Vec3 direction = new Vec3(xd, yd, zd); // richtungsvektor erstellen
        return Vec3.normalize(direction);
    }
}