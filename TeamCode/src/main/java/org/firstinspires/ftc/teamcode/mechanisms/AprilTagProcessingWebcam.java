package org.firstinspires.ftc.teamcode.mechanisms;

import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.ArrayList;
import java.util.List;

public class AprilTagProcessingWebcam {

    public enum Mode {
        APRIL_TAG,
        OFF
    }

    private final AprilTagProcessor aprilTagProcessor;
    private VisionPortal visionPortal;
    private final List<AprilTagClusterDetection> detectedTagClusters = new ArrayList<>();

    private Mode mode;
//    private List<AprilTagSingleDetection> detectedSingle = new ArrayList<>();

    public AprilTagProcessingWebcam(Position cameraPosition, YawPitchRollAngles orientation){
        setMode(Mode.OFF);
        this.aprilTagProcessor = new AprilTagProcessor.Builder()
                .setDrawTagID(true)
                .setDrawTagOutline(true)
                .setDrawAxes(true)
                .setDrawCubeProjection(true)
                .setOutputUnits(DistanceUnit.INCH, AngleUnit.RADIANS)
                .setCameraPose(cameraPosition, orientation)
                .build();
    }

    public void init(HardwareMap hardwareMap, String webcamDeviceName){
        WebcamName webcam = hardwareMap.get(WebcamName.class, webcamDeviceName);
        visionPortal = new VisionPortal.Builder()
                .setCamera(webcam)
                .setCameraResolution(new Size(640, 480))
                .addProcessor(aprilTagProcessor)
                .build();
    }

    public void update(){
        detectedTagClusters.clear();
        if (visionPortal.getProcessorEnabled(aprilTagProcessor)) {
            updateAprilTags();
        }
    }

    private void updateAprilTags(){
        ArrayList<AprilTagDetection> detectedTags = aprilTagProcessor.getDetections();
        for (AprilTagDetection detection : detectedTags){
            if(detection instanceof AprilTagClusterDetection) {
                detectedTagClusters.add((AprilTagClusterDetection) detection);
            }
        }
    }



    public List<AprilTagClusterDetection> getDetectedTagClusters(){
        return detectedTagClusters;
    }

    public AprilTagClusterDetection getClusterByName(String name){
        for(AprilTagClusterDetection cluster : detectedTagClusters){
            if(cluster.metadata.name.equalsIgnoreCase(name)){
                return cluster;
            }
        }
        return null;
    }

    public void stop(){
        if(visionPortal != null){
            visionPortal.close();
        }
    }

    public void pause(){
        if(visionPortal != null){
            visionPortal.stopStreaming();
            visionPortal.stopLiveView();
        }
    }

    public void unpause(){
        if(visionPortal != null){
            visionPortal.resumeStreaming();
            visionPortal.resumeLiveView();
        }
    }

    public void setMode(Mode mode){
        if (mode!=this.mode){
            if (mode.equals(Mode.APRIL_TAG)) {
                visionPortal.setProcessorEnabled(aprilTagProcessor, true);
                unpause();
            } else {
                visionPortal.setProcessorEnabled(aprilTagProcessor, false);
                pause();
            }
            this.mode = mode;
        }


    }
    public Pose3D getPoseEstimate(){
        double addedX = 0;
        double addedY = 0;
        double addedZ = 0;
        double addedYaw = 0;
        double addedPitch = 0;
        double addedRoll = 0;
        for (AprilTagClusterDetection cluster: detectedTagClusters) {
            addedX+=cluster.robotPose.getPosition().x;
            addedY+=cluster.robotPose.getPosition().y;
            addedZ+=cluster.robotPose.getPosition().z;
            addedYaw+=cluster.robotPose.getOrientation().getYaw();
            addedPitch+=cluster.robotPose.getOrientation().getPitch();
            addedRoll+=cluster.robotPose.getOrientation().getRoll();
        }
        if(!detectedTagClusters.isEmpty()){
            addedX/=detectedTagClusters.size();
            addedY/=detectedTagClusters.size();
            addedZ/=detectedTagClusters.size();
            addedYaw/=detectedTagClusters.size();
            addedPitch/=detectedTagClusters.size();
            addedRoll/=detectedTagClusters.size();
        }
        Position position = new Position(DistanceUnit.INCH, addedX, addedY, addedZ, System.nanoTime());
        YawPitchRollAngles angles = new YawPitchRollAngles(AngleUnit.RADIANS, addedYaw, addedPitch, addedRoll, System.nanoTime());

        return new Pose3D(position, angles);
    }

}

