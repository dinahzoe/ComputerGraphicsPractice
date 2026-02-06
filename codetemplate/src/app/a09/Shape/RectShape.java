package app.a09.Shape;

import app.a09.Hit;
import app.a09.Material.*;
import app.a09.Ray;
import cgg_tools.*;

// Rechteckige Fläche in XZ-Ebene < liegt horizontal < normale zeigt wieder nach oben wie bei Scheibe
public class RectShape implements Shape {

    private final Vec3 center;
    private final double halbeBreite;
    private final double halbeTiefe;
    private final Material material;

    // konstruktor < erstellt rechteck
    public RectShape(Vec3 center, double width, double depth, Material mat) {
        this.center = center;
        this.halbeBreite = width * 0.5;
        this.halbeTiefe = depth * 0.5;
        this.material = mat;
    }

    @Override
    public Hit intersect(Ray ray) {
        // normale der xz-ebene < zeigt nach oben in y-richtung
        Vec3 normal = Vec3.yAxis; // y-achse als normale

        // skalarprodukt von normale und strahlrichtung
        double denominator = Vec3.dot(normal, ray.direction);

        // Strahl parallel zur Ebene < also kein Schnitt < denominator nahe 0
        if (Util.almostEqual(denominator, 0.0)) {
            return null; // kein schnitt möglich < strahl läuft parallel
        }

        double t = Vec3.dot(Vec3.subtract(center, ray.origin), normal) / denominator;

        if (!ray.is_valid(t)) {
            return null; // t außerhalb des gültigen bereichs
        }

        // trefferpunkt < wo strahl die ebene trifft
        Vec3 hitpoint = ray.point_at(t);

        // abstand vom trefferpunkt zum mittelpunkt
        Vec3 abstandVonMitte = Vec3.subtract(hitpoint, center);

        // Trefferpunkt muss innerhalb der grenzen sein
        if (Math.abs(abstandVonMitte.x()) > halbeBreite || Math.abs(abstandVonMitte.z()) > halbeTiefe) {
            return null;
        }

        // Texturkoordinaten berechnen < Folie 07a Seite 8
        // r = abstandVonMitte < rx ist x komponente, rz ist z komponente
        double rx = abstandVonMitte.x();
        double rz = abstandVonMitte.z();
        
        // Formel < Folie 07a Seite 8: u = (rx + w/2) / w, v = 1 - (rz + d/2) / d
        double u = (rx + halbeBreite) / (2.0 * halbeBreite); // rx + w/2 durch w
        double v = 1.0 - (rz + halbeTiefe) / (2.0 * halbeTiefe); // 1 - (rz + d/2) durch d
        
        Vec2 uv = new Vec2(u, v);

        // Normale zur Strahlrichtung ausrichten < damit normale immer zur kamera zeigt
        if (denominator > 0) { // Strahl kommt von oben zeigt nach unten < normale umdrehen
            normal = Vec3.multiply(normal, -1.0); // normale zeigt nach unten zur kamera
        }

        return new Hit(t, hitpoint, uv, normal, material);
    }
}