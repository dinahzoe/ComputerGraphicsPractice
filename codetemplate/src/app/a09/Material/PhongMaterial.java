package app.a09.Material;
import app.a09.Hit;
import cgg_tools.*;

/**
 * PhongMaterial < wie Oberflächen Licht reflektieren
 * Ambient + Diffuse + Specular = realistische Beleuchtung
 * Blatt 7 < mit Sampler statt Color < kann Textur sein
 */
public class PhongMaterial implements Material {

    private final Sampler k_ambient; // Grundhelligkeit < sampler für texturierung
    private final Sampler k_diffuse; // Hauptfarbe < matte Reflexion < sampler
    private final Sampler k_specular; // Highlight-Farbe < sampler
    private final double shininess; // Wie eng das Highlight ist

    public PhongMaterial(Sampler ambient, Sampler diffuse, Sampler specular, double exponent) {
        this.k_ambient = ambient;
        this.k_diffuse = diffuse;
        this.k_specular = specular;
        this.shininess = exponent;
    }

    // Phong unterstützt Ambient und Direkte Beleuchtung < Folie 09a Seite 25
    @Override
    public boolean does_ambient_lighting() {
        return true;
    }

    @Override
    public boolean does_direct_lighting() {
        return true;
    }

    @Override
    public boolean does_reflection() {
        return false; // Phong reflektiert nicht (kein Spiegel)
    }

    // Ambient < Folie 04c Seite 3 < Material
    @Override
    public Color ambient(Hit hit, Color ambient_light) {
        Color material_color = k_ambient.getColor(hit.uv()); // farbe aus sampler holen
        return Color.multiply(material_color, ambient_light);
    }

    // Diffuse + Specular zusammen < Folie 04c Seite 3 < Material
    @Override
    public Color shade(Hit hit, Vec3 to_viewer, Vec3 to_light, Color incoming_light) {

        Vec3 normal = hit.normal();
        Vec2 uv = hit.uv(); // texturkoordinaten aus hit holen

        // Diffuse < Lambert
        double winkel = Vec3.dot(normal, to_light);

        double helligkeit = Math.max(0.0, winkel);
        Color diffuse_color = k_diffuse.getColor(uv); // farbe aus sampler
        Color diffuse = Color.multiply(helligkeit, diffuse_color);

        // Specular < Phong
        Vec3 reflected = Vec3.reflect(to_light, normal);
        double ausrichtung = Vec3.dot(reflected, to_viewer);
        double begrenzt = Math.max(0.0, ausrichtung);
        double glanz = Math.pow(begrenzt, shininess);
        Color specular_color = k_specular.getColor(uv); // farbe aus sampler
        Color specular = Color.multiply(glanz, specular_color);

        // Mit Lichtfarbe multiplizieren
        Color diffuse_lit = Color.multiply(diffuse, incoming_light);
        Color specular_lit = Color.multiply(specular, incoming_light);

        return Color.add(diffuse_lit, specular_lit);
    }

}