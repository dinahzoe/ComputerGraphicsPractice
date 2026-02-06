package app.a09.Shape;

import cgg_tools.*;
import static cgg_tools.Mat4x4.*;
import java.util.ArrayList;
import java.util.List;

import app.a09.Hit;
import app.a09.Ray;


public class GroupShape implements Shape {
    private final List<Shape> shapes;
    private final Mat4x4 transform;    // wo steht die gruppe? wie ist sie gedreht?
    private final Mat4x4 inv;          // rückwärtstransformation < für strahl reinschicken
    private final Mat4x4 transp_inv;   // spezielle matrix für normalen < sonst falsche beleuchtung

    // Folie 05c Seite 3
    // Gruppe ohne Transformation < objekte bleiben wo sie sind
    public GroupShape() {
        this.shapes = new ArrayList<>();
        this.transform = identity();    // keine transformation
        this.inv = identity();
        this.transp_inv = identity();
    }

    // Gruppe mit Transformation < objekte werden verschoben/gedreht/skaliert
    public GroupShape(Mat4x4 transform) {
        this.shapes = new ArrayList<>();
        this.transform = transform;     // z.B. move(1,2,3) 
        this.inv = invert(transform);   // macht transformation rückgängig
        this.transp_inv = transpose(inv); // spezielle matrix für normalen
    }

    public void add(Shape shape) {
        shapes.add(shape);
    }

    @Override
    public Hit intersect(Ray ray) {

        // strahl ist im weltsystem < objekte sind im lokalen system < strahl ins lokale system transformieren
        
        Vec3 origin = multiplyPoint(inv, ray.origin);       // startpunkt umrechnen
        Vec3 direction = multiplyDirection(inv, ray.direction); // richtung umrechnen
        Ray localRay = new Ray(origin, direction, ray.t_min, ray.t_max);
        
        // alle objekte durchgehen < welches wird zuerst getroffen
        Hit closestHit = null;
        double minDistance = Double.POSITIVE_INFINITY; 

        for (Shape shape : shapes) {
            Hit currentHit = shape.intersect(localRay); 
            if (currentHit != null && currentHit.t() < minDistance) {
                closestHit = currentHit; // neuer nähester treffer
                minDistance = currentHit.t();
            }
        }

        if (closestHit == null) {
            return null; // nichts getroffen
        }

        // treffer zurück ins weltsystem transformieren < sonst falsche position
        Vec3 hitpoint = multiplyPoint(transform, closestHit.hitpoint());      // trefferpunkt umrechnen
        Vec3 normal = multiplyDirection(transp_inv, closestHit.normal());  // normale umrechnen < braucht spezielle matrix
        normal = Vec3.normalize(normal); 
        
        // texturkoordinaten bleiben gleich 
        return new Hit(closestHit.t(), hitpoint, closestHit.uv(), normal, closestHit.material());
    }
}