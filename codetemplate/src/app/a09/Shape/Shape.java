package app.a09.Shape; 
import app.a09.Hit;
import app.a09.Ray;

/**
 * Interface für alle geometrischen Formen im Raytracer
 * Jede Form muss wissen, wie sie mit einem Strahl schneidet
 */
public interface Shape { // Interface < definiert was jede Shape-Klasse können muss
    Hit intersect(Ray ray); // jedes Shape muss diese Methode haben < nimmt einen Strahl rein, gibt Hit zurück (oder null wenn kein Treffer)
}