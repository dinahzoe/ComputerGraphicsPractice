package app.a09.Shape;

import app.a09.Hit;
import app.a09.Material.*;
import app.a09.Ray;
import cgg_tools.*;

/**
 * DiscShape repräsentiert eine Scheibe in der X-Z-Ebene
 * X-Z-Ebene bedeutet: Scheibe liegt flach < Y ist die Höhe
 */

public class DiscShape implements Shape { // DiscShape ist ein Shape < hat intersect
    private final Vec3 anchor; // Mittelpunkt der Scheibe in der X-Z-Ebene
    private final double radius; // Radius der Scheibe
    private final Material material; // ersetzt color

    // Konstruktor: Ankerpunkt, Radius und Farbe festlegen
    public DiscShape(Vec3 anchor, double radius, Material material) { 
                                                                  
        this.anchor = anchor; // Mittelpunkt
        this.radius = radius; // Radius
        this.material = material; // ersetzt color
    }

    /**
     * Schnitt mit X-Z-Ebene berechnen
     */

    @Override
    public Hit intersect(Ray ray) { 
        // Normale der X-Z-Ebene zeigt nach oben
        Vec3 normal = Vec3.yAxis;
        // Das bedeutet: die Scheibe liegt horizontal, Normale steht senkrecht drauf

        double denominator = Vec3.dot(ray.direction, normal); // direction * normal = wie stark zeigt der Strahl in
                                                              // Y-Richtung?
        // denominator = Nenner in der Formel < wenn 0, dann ist Strahl parallel zur Scheibe

        // Prüft ob Strahl parallel zur Ebene (also kein Schnitt)
        if (Util.almostEqual(denominator, 0.0)) {
            return null;
        }

        Vec3 diff = Vec3.subtract(anchor, ray.origin); // Vektor von Strahlstart zum Ankerpunkt
        // diff = wo ist die Scheibe relativ zum Strahlstart?

        double t = Vec3.dot(diff, normal) / denominator; // t berechnen mit der Formel
        // t = wie weit muss der Strahl fliegen um die Scheibe zu erreichen?

        // Prüft ob t im gültigen Bereich liegt
        if (!ray.is_valid(t)) { // ist t zwischen t_min und t_max vom Strahl?
            return null; // nein? zählt nicht
        }

        // Berechnet den Trefferpunkt auf der Ebene
        Vec3 hitpoint = ray.point_at(t); // wo genau hat der Strahl die Ebene getroffen?

        // Prüfe ob Trefferpunkt innerhalb der Scheibe liegt (Abstand zum Ankerpunkt)
        Vec3 toHit = Vec3.subtract(hitpoint, anchor); // Vektor vom Ankerpunkt zum Trefferpunkt
        // toHit = wie weit ist der Trefferpunkt vom Mittelpunkt der Scheibe entfernt?

        double distanceSquared = Vec3.dot(toHit, toHit);

        // Wenn Abstand > radius, dann außerhalb der Scheibe
        if (distanceSquared > radius * radius) { // ist Punkt weiter weg als radius?
            return null; // kein Treffer
            // Strahl hat zwar die Ebene getroffen, aber nicht die Scheibe drauf
        }

        // Texturkoordinaten berechnen 
        // toHit.x und toHit.z sind die Abstände vom Mittelpunkt
        // von -radius bis +radius normalisieren auf 0 bis 1
        double u = (toHit.x() + radius) / (2.0 * radius); // von -radius bis +radius < 0 bis 1
        double v = 1.0 - (toHit.z() + radius) / (2.0 * radius); // von -radius bis +radius < 1 bis 0
        
        Vec2 uv = new Vec2(u, v);

        // Normale zeigt nach oben, außer Strahl kommt von unten < dreht Normale um
        // (damit sie immer zur Kamera zeigt)
        if (denominator > 0) { // kommt der Strahl von unten? (denominator > 0 bedeutet Strahl zeigt nach oben)
            normal = Vec3.multiply(normal, -1.0); // dann Normale umdrehen < dann zeigt sie nach unten
            // Normale sollte immer zur Kamera zeigen für korrekte Beleuchtung
        }

        // Treffer gefunden innerhalb der Scheibe
        return new Hit(t, hitpoint, uv, normal, material); // Hit erstellen
    }
}