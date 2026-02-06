package app.a09.Sampler;

import cgg_tools.*;

public record ClipSampler(Sampler sampler) implements Sampler {
    // Folie 07c Seite 21
    @Override
    public Color getColor(Vec2 uv) {
        // uv auf [0, 0.99] begrenzen < verhindert Kanten Fehler
        var uv_clipped = new Vec2(
            Math.clamp(uv.u(), 0.0, 0.99),
            Math.clamp(uv.v(), 0.0, 0.99)
        );
        return sampler().getColor(uv_clipped);
    }
}