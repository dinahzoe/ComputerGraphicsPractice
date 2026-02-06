package app.a09.Shape;

import cgg_tools.*;
import static cgg_tools.Mat4x4.*;
import static cgg_tools.Mat4x4.multiply;
import static cgg_tools.Vec3.*;

import app.a09.Hit;
import app.a09.Material.*;
import app.a09.Ray;

// Quader aus sechs rechteckigen Flächen  
public class CuboidShape implements Shape {
    
    private final GroupShape container; // container für alle 6 seiten < hält alle seiten zusammen
    
    // konstruktor für transformierten quader < beliebige position und größe
    public CuboidShape(Vec3 center, Vec3 size, Material mat) {
        // Folie 05c Seite 2+7: translation = verschiebung zur position
        Mat4x4 translation = move(center); // Translationsmatrix: verschiebt von 0,0,0 zu center < Mat4x4.move()
        // Folie 05c Seite 2: scaling < skalierung auf größe
        Mat4x4 scaling = scale(size); // skaliert einheitswürfel auf size < Mat4x4.scale() < ansatt 1x1x1 z.B. 3×2×4 größer machen
        
        // Folie 05c Seite 4+5 < Main < multiply() verkettet transformationen < reihenfolge von rechts nach links
        Mat4x4 transform = multiply(translation, scaling); // erst skalieren dann verschieben < Mat4x4.multiply()
        
        this.container = new GroupShape(transform); // container mit gesamttransformation < GroupShape 
        
        baueSeitenflaechen(mat); // baut alle 6 rechteckseiten
    }
    
    // baut die sechs seitenflächen des würfels < eine rechteckfläche pro seite < siehe Folien
    private void baueSeitenflaechen(Material mat) {
        // Rechteck in xz-ebene < wird 6x transformiert
        RectShape rect = new RectShape(Vec3.zero, 1.0, 1.0, mat); // einheitsrechteck 1x1 < RectShape aus RectShape
        
        // Folie 05c Seite 2 < transform1 bis transform6 für die 6 Seiten verwenden
        
        // obere fläche < y-positiv < decke
        Mat4x4 transform1 = move(new Vec3(0.0, 0.5, 0.0)); // verschiebt rechteck 0.5 nach oben < Mat4x4.move()
        fuegeSeiteHinzu(rect, transform1); 
        
        // untere fläche < y-negativ < boden
        Mat4x4 transform2 = multiply(move(new Vec3(0.0, -0.5, 0.0)), rotate(zAxis, 180.0));
        fuegeSeiteHinzu(rect, transform2);
        
        // linke seitenfläche < x-negativ < links vom quader
        Mat4x4 transform3 = multiply(move(new Vec3(-0.5, 0.0, 0.0)), rotate(zAxis, 90.0)); 
        fuegeSeiteHinzu(rect, transform3); 
        
        // rechte seitenfläche < x-positiv < rechts vom quader
        Mat4x4 transform4 = multiply(move(new Vec3(0.5, 0.0, 0.0)), rotate(zAxis, -90.0));
        fuegeSeiteHinzu(rect, transform4); 
        
        // vordere fläche < z-negativ < vorne
        Mat4x4 transform5 = multiply(move(new Vec3(0.0, 0.0, -0.5)), rotate(xAxis, 90.0));
        fuegeSeiteHinzu(rect, transform5); 
        
        // hintere fläche < z-positiv < hinten
        Mat4x4 transform6 = multiply(move(new Vec3(0.0, 0.0, 0.5)), rotate(xAxis, -90.0));
        fuegeSeiteHinzu(rect, transform6); 
    }
    
    // transformierte seite zum container < helper
    private void fuegeSeiteHinzu(RectShape rect, Mat4x4 transform) {
        GroupShape group = new GroupShape(transform);
        group.add(rect); 
        container.add(group); 
    }
    
    @Override
    public Hit intersect(Ray ray) {
        return container.intersect(ray); // container schnitttest < GroupShape.intersect
    }
}