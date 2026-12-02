package org.firstinspires.ftc.teamcode.opmodes.auto.paths;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.data.Alliance;
public class Newpaths {

    private static final PoseFactory poseFactory = PoseFactory.degrees();
    public PoseFactory getPoseFactory(){
        return poseFactory;
    }

    public Newpaths(Alliance alliance){
        mirrorPose(alliance);
    }

    // WE ARE ALWAYS MAKING RED SIDE POSES
    private void mirrorPose(Alliance alliance){
        if (alliance == Alliance.BLUE) {
            poseFactory.mirrorX((141.5/2));
            poseFactory.mirrorY((141.5/2));
        }
    }

    private final Pose startFacingUpHive = poseFactory.of(59, 10, 90);
    private final Pose gardenLineup = poseFactory.of(8.5, 14.5, 270);
    private final Pose gardenPickup = poseFactory.of(8.5, 9.5, -90);
    private final Pose beforeShootToTurn = poseFactory.of(59, 120, -90);
    private final Pose point5 = poseFactory.of(59, 132, 90);

    public Path startToGardenLineup() {
        return Paths.line(startFacingUpHive, gardenLineup).constant(gardenLineup);
    }

    public Path gardenPickup() {
        return Paths.line(gardenLineup, gardenPickup).tangent();
    }

    public Path pickupBackToStart() {
        return Paths.line(gardenPickup, startFacingUpHive).constant(startFacingUpHive);
    }

    public Path StartToTurnSpot() {
        return Paths.line(startFacingUpHive, beforeShootToTurn).constant(beforeShootToTurn);
    }

    public Path turnSpotToShoot2() {
        return Paths.line(beforeShootToTurn, point5).constant(point5);
    }
}
