package app.a09;

import java.util.ArrayList;
import java.util.List;

import app.Image;
import cgg_tools.*;
import static app.a09.ConstantColorHelpers.CC;
import app.a09.Sampler.*;
import app.a09.Shape.*;
import app.a09.Material.*;
import app.a09.Light.*;

public class Main {

    public static void main(String[] args) {

        final int width = 1920;
        final int height = 1080;

        Image image = new Image(width, height);

        // Materialien

        Material diffuseRed = new DiffuseMaterial(
                CC(new Color(0.8, 0.2, 0.2)));

        Material diffuseGreen = new DiffuseMaterial(
                CC(new Color(0.2, 0.7, 0.3)));

        Material mirror = new MirrorMaterial(new Color(0.9, 0.85, 0.7));

        Material diffuseFloor = new DiffuseMaterial(
                CC(new Color(0.6, 0.6, 0.6)));

        Material backgroundEmitter = new DiffuseEmitterMaterial(
                CC(new Color(4.0, 4.2, 5.0)));

        Material sphereEmitter = new DiffuseEmitterMaterial(
                CC(new Color(15.0, 8.0, 2.0)));

        // Licht

        List<Light> lights = new ArrayList<>();

        lights.add(new DirectionalLight(
                new Vec3(-0.5, -1.0, -0.3),
                new Color(0.8, 0.8, 0.8)));

        // Szene

        GroupShape world = new GroupShape();

        world.add(new BackgroundShape(backgroundEmitter));

        world.add(new DiscShape(
                new Vec3(0.0, -0.6, -3.0),
                4.0,
                diffuseFloor));

        world.add(new SphereShape(
                new Vec3(-1.2, 0.0, -3.0),
                0.5,
                diffuseRed));

        world.add(new SphereShape(
                new Vec3(0.5, 0.1, -2.6),
                0.4,
                mirror));

        world.add(new SphereShape(
                new Vec3(1.2, -0.2, -3.2),
                0.55,
                diffuseGreen));

        world.add(new SphereShape(
                new Vec3(0.0, 1.5, -2.5),
                1, 
                sphereEmitter)); // Je größer = desto besser fürs Path Tracing

        // Rendering

        Camera camera = new Camera(width, height, 60.0);

        Scene scene = new Scene(world, lights, new Color(0.05, 0.05, 0.08));

        Raytrace raytrace = new Raytrace(camera, scene);

        GridSampler grid = new GridSampler(raytrace, 40, 40);

        image.sample(grid);
        image.writePNG("a09-own-scene.png");
    }
}
