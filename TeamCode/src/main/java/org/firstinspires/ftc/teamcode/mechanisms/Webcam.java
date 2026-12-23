//package org.firstinspires.ftc.teamcode.mechanisms;
//
//import com.pedropathing.follower.Follower;
//
//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
//import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
//import org.firstinspires.ftc.robotcore.external.navigation.Position;
//import org.firstinspires.ftc.teamcode.RobotConstants.VisionConstants;
//import org.firstinspires.ftc.teamcode.mechanisms.AprilTagProcessingWebcam;
//import com.pedropathing.ftc.FTCCoordinates;
//import com.pedropathing.ftc.R;
//import com.pedropathing.ftc.PoseConverter;
//import com.pedropathing.math.Pose;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//
//import dev.nextftc.robot.Mechanism;
//
//public class Webcam implements Mechanism {
////    private final AprilTagProcessingWebcam aprilTagProcessingWebcam;
//    private Follower follower;
//    public Webcam(){
////        aprilTagProcessingWebcam = new AprilTagProcessingWebcam(VisionConstants.cameraPosition,VisionConstants.cameraOrientation);
//    }
//
//    public void init(HardwareMap hw){
////        aprilTagProcessingWebcam.init(hw, VisionConstants.webcamDeviceName);
//    }
//
//    @Override
//    public void periodic() {
////        if(VisionConstants.useWebcam){
////            aprilTagProcessingWebcam.update();
////            if (follower != null &&
////                VisionConstants.useAprilTagLocalization &&
////                aprilTagProcessingWebcam.getNumberOfDetectedClusters() >= VisionConstants.minimumClustersForLocalization){
////                    follower.setPose(convertPose(aprilTagProcessingWebcam.getPoseEstimate()));
////            }
////        }
//
//    }
//
////    public  AprilTagProcessingWebcam getAprilTagProcessingWebcam(){return aprilTagProcessingWebcam;}
//
//    private Pose convertPose(Pose3D pose3D){
//        Position position = pose3D.getPosition().toUnit(DistanceUnit.INCH);
//        double x = position.x;
//        double y = position.y;
//        double heading = pose3D.getOrientation().getYaw(AngleUnit.RADIANS);
//        return new Pose(y + 72, 72 - x, heading - Math.PI / 2);
//    }
//
//
//    public void setFollower(Follower follower){
//        this.follower = follower;
//    }
//
//}
