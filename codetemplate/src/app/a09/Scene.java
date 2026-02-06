package app.a09; 
import cgg_tools.*;
import java.util.List;

import app.a09.Light.Light;
import app.a09.Shape.Shape;

// Scene kapselt komplette Szene < Folie 04c Seite 7

public record Scene(
    Shape shapes,                // Alle Shapes 
    List<Light> lights,          // Liste von Lichtquelle
    Color ambient_light          // Umgebungslicht
) {
 
}
