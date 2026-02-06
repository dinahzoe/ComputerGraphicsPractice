package app.a09.Shape; 
import app.a09.Hit;
import app.a09.Material.*;
import app.a09.Ray;
import cgg_tools.*; 

/**
 * BackgroundShape repräsentiert den Hintergrund im Unendlichen -> liefert immer einen Treffer, wenn kein anderes Objekt getroffen wurde
 */
public class BackgroundShape implements Shape { 

   private final Material material;
    
    public BackgroundShape(Material material) {
        this.material = material;
    }

   
    @Override 
    public Hit intersect(Ray ray) { // checkt ob der Strahl den Hintergrund trifft, tut es normalerweise immer
        // t = unendlich, weil Hintergrund im Unendlichen liegt
        double t = Double.POSITIVE_INFINITY; // t ist wie weit geht der Strahl, srpich hier unendlich weit, deshalb ist der Hintergrund immer am weitesten weg
        
        // Trefferpunkt: Strahl ins Unendliche geschossen
        Vec3 hitpoint = ray.direction; // es gibt keinen echten Trefferpunkt im Unendlichen, also nimmt man einfach die Strahlrichtung
        
        // Normale zeigt zurück zur Kamera (gegen Strahlrichtung) < wichtig für Beleuchtung später 
        Vec3 normal = Vec3.multiply(ray.direction, -1.0); 
        
         // Texturkoordinaten < hier erst mal (0,0)
        Vec2 uv = new Vec2(0.0, 0.0);
        
        // Hintergrund hat immer seine feste Farbe
        return new Hit(t, hitpoint, uv, normal, material);
    }
}