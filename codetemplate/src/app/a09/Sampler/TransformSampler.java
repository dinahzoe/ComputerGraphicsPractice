package app.a09.Sampler;

import cgg_tools.*;
import static cgg_tools.Mat4x4.*;

// TransformSampler < transformiert uv Koordinaten
// Folie 07c Seite 7

public class TransformSampler implements Sampler {
    
    private final Sampler sampler;
    private final Mat4x4 transformation;
    
    public TransformSampler(Sampler sampler, Mat4x4 transformation) {
        this.sampler = sampler;
        this.transformation = transformation;
    }
    
    @Override
    public Color getColor(Vec2 uv) {  // farbe für pixel an uv position holen

        // uv von 2D nach 3D für Mat4x4 < z=0 weil uv flach ist
        Vec3 uv3dPoint = new Vec3(uv.u(), uv.v(), 0.0);
        
        // transformation anwenden verschieben usw.
        Vec3 transformed3d = multiplyPoint(transformation, uv3dPoint);
        
        // farbe am transformierten uv punkt vom inneren sampler holen
        return sampler.getColor(new Vec2(transformed3d.x(), transformed3d.y()));
    }
}