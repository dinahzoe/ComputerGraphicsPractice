package app.a09.Sampler;

import cgg_tools.*;

public class ConstantColor implements Sampler {
    private final Color color;

    public ConstantColor(Color color) {
        this.color = color;
    }

    @Override
    public Color getColor(Vec2 uv) {
        return color;
    }

}
