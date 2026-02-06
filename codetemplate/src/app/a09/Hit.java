package app.a09;
import app.a09.Material.*;

import cgg_tools.*;
/**
 * Hit speichert Material und Texturkoordinaten
 * texCoords = (u,v) für Texturierung < u und v zwischen 0 und 1
 */

public record Hit(double t, Vec3 hitpoint, Vec2 uv, Vec3 normal, Material material) {
    
}
/* 
public class Hit {
    private double t;            // wie weit war der Strahl unterwegs bis zum Treffer?
    private Vec3 hit;            // an welchem genauen Punkt im Raum war der Treffer?
    private Vec3 normalVector;   // in welche Richtung zeigt die Oberfläche an der Stelle? (wichtig für Licht)
    private Color hitColor;      // welche Farbe hat die Kugel, die getroffen wurde?

    // wenn wir einen Treffer gefunden haben, machen wir ein Hit-Objekt und packen alles rein
    public Hit(double t, Vec3 hit, Vec3 normalVector, Color hitColor) {
        this.t = t;                  // Entfernung bis zum Treffer speichern
        this.hit = hit;              // Position des Treffers speichern
        this.normalVector = normalVector; // Richtung der Oberfläche speichern (für Beleuchtung später)
        this.hitColor = hitColor;    // Farbe der Kugel speichern
    }

    // gibt zurück wie weit der Treffer entfernt war
    // brauchen wir um rauszufinden welcher Treffer der nächste ist
    public double getT() {
        return t;
    }

    // gibt den Punkt zurück wo der Treffer war
    public Vec3 getHit() {
        return hit;
    }

    // gibt die Normale zurück (also den Vektor der senkrecht auf der Oberfläche steht)
    // sehr wichtig für die Beleuchtung, damit weiß man in welche Richtung die Fläche zeigt
    public Vec3 getNormalVector() {
        return normalVector;
    }

    // gibt die Farbe zurück die die Kugel an der Stelle hat
    public Color getHitColor() {
        return hitColor;
    }
}*/