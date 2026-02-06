package app.a09.Light;
import cgg_tools.*;

/**
 * Simuliert weit entfernte Lichtquelle < z.B. Sonne < Licht kommt überall aus gleicher Richtung
 * < Main
 */
public class DirectionalLight implements Light {
    
    private final Vec3 light_direction;  // Richtung in die Licht scheint
    private final Color incoming_light;  // Farbe/Intensität
    
    public DirectionalLight(Vec3 direction, Color intensity) {
        this.light_direction = Vec3.normalize(direction);  //wird hier schon normaisiert
        this.incoming_light = intensity; 
    }
    
    // Richtung zur Lichtquelle 
    @Override
    public Vec3 to_light(Vec3 receiver_point) {
        // Negieren, also vom Punkt zum Licht statt vom Licht weg 
        return Vec3.multiply(light_direction, -1.0);
    }
    
    //Distanz zur Lichtquelle 
    @Override
    public double distance(Vec3 receiver_point) {
        // wichtig für Schatten
        return Double.MAX_VALUE;
    }
    
    //Lichtfarbe am Punkt (der Oberfläche, welcher beleuchtet wird) < Bei direktionalem Licht überall gleich 
    @Override
    public Color color_at(Vec3 receiver_point) {
        return incoming_light;
    }
}

