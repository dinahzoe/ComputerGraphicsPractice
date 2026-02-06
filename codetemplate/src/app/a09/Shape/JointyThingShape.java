package app.a09.Shape;

import cgg_tools.*;
import static cgg_tools.Mat4x4.*;

import app.a09.Material.*;
import app.a09.Hit;   
import app.a09.Ray;

public class JointyThingShape implements Shape {

    private final GroupShape creature;

    public JointyThingShape(
            double shoulder_angle,
            double elbow_angle,
            double body_height,
            double arm_length,
            Material body_mat,
            Material arm_mat) {

        creature = new GroupShape(); // hauptgruppe < folie 7 szenengraph

        // körper als zylinder in der mitte < folie 26 beispiel
        GroupShape body = new GroupShape();
        body.add(new ClosedCylinderShape(0.3, -body_height / 2, body_height / 2, body_mat, body_mat));
        creature.add(body);

        // kopf als kugel oben auf körper < folie 8-11 schneemann mit kugeln
        creature.add(new SphereShape(new Vec3(0, body_height / 2 + 0.25, 0), 0.25, body_mat));

        // linker arm < kette mit schulter und ellenbogen
        GroupShape left_arm = buildArm(
                shoulder_angle,
                elbow_angle,
                arm_length,
                arm_mat,
                -1.0); // links also negative x richtung
        creature.add(left_arm);

        // rechter arm < zweite kette
        GroupShape right_arm = buildArm(
                -shoulder_angle, // entgegengesetzter winkel für symmetrie
                -elbow_angle,
                arm_length,
                arm_mat,
                1.0); // rechts also positive x richtung
        creature.add(right_arm);
    }

    
     // bautein arm mit schulter und ellenbogen 
    private GroupShape buildArm(
            double shoulder_angle,
            double elbow_angle,
            double arm_length,
            Material mat,
            double side) { // -1 für links, 1 für rechts

        // schultergelenk transformation < folie 43 rotation im schultergelenk
        Mat4x4 shoulder_transform = multiply(
                move(new Vec3(side * 0.35, 0.1, 0)), // zur seite und nach oben verschieben < schulterposition
                rotate(Vec3.zAxis, shoulder_angle)    // rotation im schultergelenk < folie 43 rsg
        );
        GroupShape shoulder = new GroupShape(shoulder_transform);

        // oberarm als zylinder < folie 34-40 

        shoulder.add(new ClosedCylinderShape(0.08, 0, arm_length, mat, mat));

        // ellenbogengelenk transformation < hängt von schulter ab
        Mat4x4 elbow_transform = multiply(
                move(new Vec3(0, arm_length, 0)), // zum ende des oberarms < folie 41 transformationspfad
                rotate(Vec3.zAxis, elbow_angle) // rotation im ellenbogengelenk
        );
        GroupShape elbow = new GroupShape(elbow_transform);

        // unterarm als zylinder 
        elbow.add(new ClosedCylinderShape(0.06, 0, arm_length * 0.8, mat, mat));

        // hand als kleine kugel am ende
        elbow.add(new SphereShape(new Vec3(0, arm_length * 0.8, 0), 0.1, mat));

        shoulder.add(elbow); // ellenbogen zur schulter hinzufügen

        return shoulder;
    }

    @Override
    public Hit intersect(Ray ray) {
        return creature.intersect(ray);
    }
}