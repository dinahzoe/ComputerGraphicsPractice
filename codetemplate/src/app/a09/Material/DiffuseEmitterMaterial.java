package app.a09.Material;

import app.a09.Hit;
import cgg_tools.*;

/**
 * DiffuseEmitterMaterial < Material das Licht emittiert
 * Keine Reflexion, keine direkte Beleuchtung, nur Emission
 */

public class DiffuseEmitterMaterial implements Material {

    private final Sampler emitted_color; // Farbe des emittierten Lichts

    public DiffuseEmitterMaterial(Sampler emitted_color) {
        this.emitted_color = emitted_color;
    }

    //  Folie 09b Seite 17

    @Override
    public boolean does_emission() {
        return true; // Emitter emittiert Licht 
    }

    // Gibt die emittierte Farbe zurück
    @Override
    public Color emission(Hit hit, Vec3 to_viewer) {
        return emitted_color.getColor(hit.uv());
    }
}