package org.firstinspires.ftc.teamcode.opmodes.teleop;


import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Scheduler;

import org.firstinspires.ftc.teamcode.RobotConstants;
import org.firstinspires.ftc.teamcode.mechanisms.touchpad.Touchpad;
import org.firstinspires.ftc.teamcode.opmodes.auto.paths.PathsAndPoses;
import org.firstinspires.ftc.teamcode.robot.ForceBot;

import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.triggers.CommandGamepad;
import dev.nextftc.robot.triggers.Trigger;


public abstract class BaseTeleOp extends NextOpMode {
    public final ForceBot robot;
    CommandGamepad gp1;
    public static Touchpad touchpad;
    CommandGamepad gp2;


    public BaseTeleOp(ForceBot robot) {
        super(robot);
        this.robot = robot;
        Scheduler.reset();
    }

    @Override
    public void start() {

        Trigger.Companion.getDefaultEventLoop().clear();


        if (gp1==null) {gp1=new CommandGamepad(gamepad1);}
        if (gp2==null) {gp2=new CommandGamepad(gamepad2);}
        if (touchpad==null) {touchpad=new Touchpad(gamepad2);}


        robot.init(); // MUST CALL BEFORE RUNNING STUFF

        // Reset Heading
        gp2.start().or(gp2.triangle()).onTrue(instant(()->robot.getFollower().localizer.setHeading(0)));
//        gp2.back().onTrue(instant(() -> robot.getFollower().setPose(PathsAndPoses.startFacingUpHive)));
//      -------- Gamepad 1 & 2 --------

// The UH-OH something got stuck.™ Rotates everything backward while the back button is being held
        gp1.back().or(gp2.back()).whileTrue(robot.runEverythingReverse());

        gp1.x()
                .onTrue(robot.getArms().toggleCommand().with(robot.getIntake().toggleCommand()));
        gp1.start().onTrue(robot.getArms().stopArmsCommand());

//      ---------- Gamepad 1 ----------

        // AutoDrive™ to the shoot pose and shoot. (only while A is being held)
//        gp1.a().or(gp1.cross())
//                .whileTrue(robot.driveToShootSpotThenShoot())
//                .onFalse(instant(()->robot.getDrivetrain().getDefaultCommand().schedule()));

        // Intake while the Left Bumper is being held
        gp1.leftBumper().or(gp2.leftBumper())
                .onTrue(robot.getIntake().intakeCommand())
                .onFalse(robot.getIntake().stopIntakeCommand());

        // Shoot with just a rpm with the right bumper held down
        gp1.y()
                .whileTrue(robot.shootAtRPM(RobotConstants.BackupFlywheelConstants.backupFlywheelSpeed + 100));

        // Turn to target (whilst still allowing movement) and shoot while the Right Trigger is being held
//        gp1.leftTrigger().isOver(0.2)
//                .whileTrue(robot.turnToTargetAndShoot(gamepad1))
//                .onFalse(instant(()->robot.getDrivetrain().getDefaultCommand().schedule()));

        // Shoot normally (without moving the drivetrain) while the left trigger is being held
        gp1.rightTrigger().isOver(0.2).and(gp1.leftTrigger().isUnder(0.2)).whileTrue(robot.shoot());
        gp1.leftTrigger().isOver(0.2).and(gp1.rightTrigger().isUnder(0.2)).whileTrue(robot.boost1Shoot());

        // Runs the intake backward while D-pad down is held
        gp1.b()
                .onTrue(parallel(robot.getIntake().outtakeCommand(), robot.getWindmill().reverseCommand()))
                .onFalse(sequential(robot.getIntake().stopIntakeCommand(), robot.getWindmill().stopCommand()));

        // Runs the windmill backward while D-pad right is held
        gp1.dpadRight()
                .onTrue(robot.getWindmill().reverseCommand())
                .onFalse(robot.getWindmill().stopCommand());
        gp1.dpadLeft()
                .onTrue(robot.getWindmill().forwardCommand())
                .onFalse(robot.getWindmill().stopCommand());

        gp1.dpadDown()
                .onTrue(robot.getIntake().outtakeCommand())
                .onFalse(robot.getIntake().stopIntakeCommand());

    }

    @Override
    public void periodic() {
        robot.getFollower().update();
    }

    @Override
    public void end() {
        robot.getIntake().stop();
        robot.getFlywheel().deactivate();
        robot.getWindmill().stop();
        robot.getDrivetrain().stop();
    }
}
