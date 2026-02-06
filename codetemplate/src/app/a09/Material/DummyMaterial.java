package app.a09.Material;
import app.a09.Hit;
import cgg_tools.*;

// Da zum testen, ob das Materialsystem funktioniert
public class DummyMaterial implements Material {
    
    @Override
    public Color ambient(Hit hit, Color ambient_light) {
        // Kein ambient für Dummy
        return Color.black;
    }
    
    @Override
    public Color shade(Hit hit, Vec3 to_viewer, Vec3 to_light, Color incoming_light) {
        // Feste Farbe für Test
        Color test_color = new Color(0.8, 0.3, 0.5);
        
        return shade(hit.normal(), test_color);
    }
    
    private static Color shade(Vec3 normal, Color color) {
        // Lichtrichtung fest 
        Vec3 lightDir = Vec3.normalize(new Vec3(1.0, 1.0, 0.5));
        
        // Winkel zwischen Licht und Normale        
        // Negative Werte abschneiden < Licht von hinten
        double cos_angle = Math.max(0.0, Vec3.dot(lightDir, normal));
        
        // 90% diffus, 10% ambient 
        Color ambient = Color.multiply(0.1, color);
        Color diffuse = Color.multiply(0.9 * cos_angle, color);
        
        return Color.add(ambient, diffuse);
    }
}