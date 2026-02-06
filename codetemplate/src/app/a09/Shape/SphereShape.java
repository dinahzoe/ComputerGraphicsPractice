package app.a09.Shape; 

import app.a09.Hit;
import app.a09.Material.*;
import app.a09.Ray;
import cgg_tools.*;

// SphereShape.java
// Diese Klasse beschreibt eine Kugel in 3D

// Hier implementiert die Kugel das Shape-Interface, Folie 04c

public class SphereShape implements Shape { 
    private final Vec3 center;  
    private final double radius;  
    private final Material material;  // Material statt Color

    // Konstruktor
    public SphereShape( Vec3 center, double radius, Material material) { 
        this.center = center; 
        this.radius = radius;  
        this.material = material;
    }

    // Checkt, ob ein Ray die Kugel trifft
    @Override 
    public Hit intersect(Ray ray) { // nimmt einen Strahl rein, gibt Hit zurück wenn Treffer, sonst null
       
        Vec3 oc = Vec3.subtract(ray.origin, center); 
        // oc = "origin minus center" = wo ist der Strahl relativ zur Kugel?
        
        double a = Vec3.dot(ray.direction, ray.direction); 
        
        double b = 2.0 * Vec3.dot(oc, ray.direction);      
        
        double c = Vec3.dot(oc, oc) - radius * radius;    
        
        double discriminant = b * b - 4.0 * a * c;      
        // Diskriminante < gibt's Schnittpunkte
        // negativ = keine Lösung = Strahl geht an Kugel vorbei
        // 0 = eine Lösung = Strahl berührt Kugel genau
        // positiv = zwei Lösungen = Strahl geht durch Kugel (rein und raus)

        // wenn Diskriminante negativ, gibt keinen Schnitt
        if (discriminant < 0.0) { // keine Lösung möglich
            return null; // dann trifft der Strahl die Kugel nicht
        }

        // kleinerer t-Wert wählen = der erste Schnittpunkt vor der Kamera
        double t = (-b - Math.sqrt(discriminant)) / (2.0 * a);
        
        if (!ray.is_valid(t)) { // ist t im gültigen Bereich des Strahls? (zwischen t_min und t_max)
            return null; 
        }

        Vec3 hitpoint = ray.point_at(t); // Punkt im Raum berechnen wo der Strahl die Kugel trifft
        
        Vec3 normal = Vec3.normalize(Vec3.divide(Vec3.subtract(hitpoint, center), radius)); // Normale berechnen < Vektor von Kugelzentrum zum Trefferpunkt

        // Folie 07c Seite 17 < Texturkoordinaten für die Kugel berechnen

        // Position relativ zum Kugelmittelpunkt
        Vec3 relative = Vec3.subtract(hitpoint, center);
        
        // Winkel berechnen
        // Folie 14 < angleUpDown = acos(y/r) < Winkel von oben nach unten < 0 bis PI
        double angleUpDown = Math.acos(relative.y() / radius);
        
        // Folie 14 < angleAround = PI - atan2(z,x) < Winkel ringsherum < 0 bis 2*PI
        double angleAround = Math.PI - Math.atan2(relative.z(), relative.x());
        
        // Umrechnen in Texturkoordinaten < 0 bis 1
        // Folie 17 < u = angleAround / (2*PI) < horizontal 
        // Folie 17 < v = 1 - angleUpDown/PI < vertikal
        double u = angleAround / (2.0 * Math.PI);
        double v = 1.0 - (angleUpDown / Math.PI);
        
        Vec2 uv = new Vec2(u, v);

        return new Hit(t, hitpoint, uv, normal, material);

    }
}