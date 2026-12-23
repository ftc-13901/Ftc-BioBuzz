package org.firstinspires.ftc.teamcode.mechanisms;

import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.data.Alliance;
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

    private AprilTagProcessor aprilTagProcessor;
    private VisionPortal visionPortal;
    private final List<AprilTagClusterDetection> detectedTagClusters = new ArrayList<>();
    private final List<AprilTagClusterDetection> redDetectedTagClusters = new ArrayList<>();
    private final List<AprilTagClusterDetection> blueDetectedTagClusters = new ArrayList<>();
    private boolean initalized = false;
    private final Position cameraPosition;
    private final YawPitchRollAngles orientation;

    private Mode mode;
//    private List<AprilTagSingleDetection> detectedSingle = new ArrayList<>();

    public AprilTagProcessingWebcam(Position cameraPosition, YawPitchRollAngles orientation){
        this.cameraPosition=cameraPosition;
        this.orientation=orientation;
        setMode(Mode.APRIL_TAG);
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
        if(initalized){
            visionPortal.close();

            this.aprilTagProcessor = new AprilTagProcessor.Builder()
                    .setDrawTagID(true)
                    .setDrawTagOutline(true)
                    .setDrawAxes(true)
                    .setDrawCubeProjection(true)
                    .setOutputUnits(DistanceUnit.INCH, AngleUnit.RADIANS)
                    .setCameraPose(cameraPosition, orientation)
                    .build();
        }
        WebcamName webcam = hardwareMap.get(WebcamName.class, webcamDeviceName);
        visionPortal = new VisionPortal.Builder()
                .setCamera(webcam)
                .setCameraResolution(new Size(640, 480))
                .addProcessor(aprilTagProcessor)
                .build();
        initalized=true;
    }

    public void update(){
        if(!initalized){
            return;
        }
        detectedTagClusters.clear();
        blueDetectedTagClusters.clear();
        redDetectedTagClusters.clear();
        if (visionPortal.getProcessorEnabled(aprilTagProcessor)) {
            updateAprilTags();
        }
    }

    private void updateAprilTags(){
        ArrayList<AprilTagDetection> detectedTags = aprilTagProcessor.getDetections();
        for (AprilTagDetection detection : detectedTags){
            if(detection instanceof AprilTagClusterDetection) {
                detectedTagClusters.add((AprilTagClusterDetection) detection);
                if(((AprilTagClusterDetection) detection).metadata.name.toLowerCase().startsWith("r")){
                    redDetectedTagClusters.add((AprilTagClusterDetection) detection);
                } else {
                    blueDetectedTagClusters.add((AprilTagClusterDetection) detection);
                }
            }
        }
    }



    public List<AprilTagClusterDetection> getDetectedTagClusters(){
        return detectedTagClusters;
    }

    public int getNumberOfDetectedClusters(){
        return detectedTagClusters.size();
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
    public void turnOn(){
        setMode(Mode.APRIL_TAG);

        unpause();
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
        if(!initalized){
            return;
        }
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

    public List<AprilTagClusterDetection> getDetectedTagClusters(Alliance allianceColor){

        if(allianceColor.equals(Alliance.BLUE)){
            return blueDetectedTagClusters;
        } else if(allianceColor.equals(Alliance.RED)){
            return redDetectedTagClusters;
        } else {
            return detectedTagClusters;
        }
    }

    public Pose3D getPoseOfUpHiveInRelationToCamera(Alliance allianceColor){
        List<AprilTagClusterDetection> coloredClusters = getDetectedTagClusters(allianceColor);
        for(AprilTagClusterDetection cluster : coloredClusters){
            if(Math.abs(cluster.ftcPose.roll)<Math.PI/2){
                Position p = cluster.robotPose.getPosition();
                YawPitchRollAngles ypr = cluster.robotPose.getOrientation();
                return new Pose3D(p, ypr);
            }
        }
        return null;
    }

    public boolean canSeeAprilTag(){
        return !detectedTagClusters.isEmpty();
    }

    public boolean canSeeAprilTag(Alliance allianceColor){
        return !getDetectedTagClusters(allianceColor).isEmpty();
    }

    public boolean canSeeAprilTag(String name){
        for(AprilTagClusterDetection cluster : detectedTagClusters){
            if(cluster.metadata.name.equalsIgnoreCase(name)){
                return true;
            }
        }
        return false;
    }

    public boolean hiveClusterIsUp(String name){
        List<AprilTagClusterDetection> coloredClusters = getDetectedTagClusters();
        for(AprilTagClusterDetection cluster : coloredClusters){
            if(cluster.metadata.name.equalsIgnoreCase(name) && Math.abs(cluster.ftcPose.roll) < Math.PI / 2){
                return true;
            }
        }
        return false;
    }

    /** just leave off the "red" or "blue" in the name */
    public boolean hiveClusterIsUp(String name, Alliance allianceColor){
        List<AprilTagClusterDetection> coloredClusters = getDetectedTagClusters(allianceColor);
        for(AprilTagClusterDetection cluster : coloredClusters){
            if(cluster.metadata.name.toLowerCase().contains(name.toLowerCase()) && Math.abs(cluster.ftcPose.roll) < Math.PI / 2){
                return true;
            }
        }
        return false;
    }



}

