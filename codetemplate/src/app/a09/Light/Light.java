package app.a09.Light;
import cgg_tools.*;

/**
 * Interface für Lichtquellen im Raytracer <  gibt Regeln vor
 * 
 * Folie 04c Seite 6 und 11
 * 
 * Jede Lichtquelle muss wissen:
 */
public interface Light { 

    // Richtung vom Trefferpunkt zur Lichtquelle  < wie Licht auf der Oberfläche auftrifft < Berechnung Phong (diffuse und speculare Reflexion)
    Vec3 to_light(Vec3 receiver_point);
    
    /**
     * Distanz vom Trefferpunkt zur Lichtquelle
     * Wird für Schattenstrahlen benötigt < t_max Parameter
     */
    double distance(Vec3 receiver_point);
    
    // Lichtfarbe/ Intensität der Lichtquelle am Punkt
    Color color_at(Vec3 receiver_point);
}
