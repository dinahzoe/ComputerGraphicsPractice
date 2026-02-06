package app.a09;

import cgg_tools.*;

// Ray.java
// Strahl im 3D-Raum
// Jeder Strahl braucht: Wo startet er? Wohin geht er? Wie weit darf er fliegen?

public class Ray {
    public final Vec3 origin;      // wo der Strahl losgeht < meistens bei der Kamera
    public final Vec3 direction;   // in welche Richtung der Strahl fliegt
    public final double t_min;     // ab hier ist der Strahl "aktiv" (kann Sachen treffen)
    public final double t_max;     // bis hierhin fliegt der Strahl, danach nicht mehr

    // wenn wir einen neuen Strahl machen, müssen wir ihm alle seine Eigenschaften mitgeben
    public Ray(Vec3 origin, Vec3 direction, double t_min, double t_max) {
        this.origin = origin;       // wo der Strahl startet
        this.direction = direction; // wohin er zeigt
        this.t_min = t_min;         // ab wann gilt der Strahl
        this.t_max = t_max;         // bis wann gilt der Strahl
    }

    // rechnet aus: wenn ich den Strahl eine Strecke t weit gehe, wo lande ich dann?
    // P(t) = origin + t*direction
    public Vec3 point_at(double t) {
        // origin = Startpunkt, direction = Richtungsvektor, t = wie weit wir gehen
        // origin + t*direction gibt uns den Punkt im Raum
        return Vec3.add(origin, Vec3.multiply(direction, t));
    }

    // guckt nach ob ein t überhaupt erlaubt ist
    // also ob der Punkt zwischen t_min und t_max liegt
    public boolean is_valid(double t) {
        // nur wenn t größer als t_min UND kleiner als t_max ist, ist es ok
        return this.t_min <= t && t <= this.t_max;
    }
}

