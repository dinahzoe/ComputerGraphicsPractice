package app.a09;

import cgg_tools.*;

/**
 * Helfer-Funktionen um Material-Erzeugung zu vereinfachen
 */
public class ConstantColorHelpers {
    
    /**
     * Erzeugt ConstantColorSampler aus Color
     */
    public static Sampler CC(Color c) {
        return new ConstantColorSampler(c);
    }
    
    /**
     * Erzeugt ConstantColorSampler mit Helligkeitsfaktor
     */
    public static Sampler CC(Color c, double weight) {
        return new ConstantColorSampler(Color.multiply(c, weight));
    }
    
    /* 
     Beispiel in Main:
     import static app.a06.MaterialHelpers.*;
    
     Material red_phong = new PhongMaterial(
         CC(Color.black),
         CC(Color.red),
         CC(Color.black),
         20
     );
    */
}
