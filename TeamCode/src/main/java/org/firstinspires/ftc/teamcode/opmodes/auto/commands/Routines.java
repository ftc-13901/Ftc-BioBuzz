package org.firstinspires.ftc.teamcode.opmodes.auto.commands;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.opmodes.auto.paths.PathsAndPoses;
import org.firstinspires.ftc.teamcode.robot.ForceBot;

public class Routines {
    private final ForceBot robot;
    private final PathsAndPoses paths;
    private final AutoCommands commands;

    public Routines(ForceBot robot){
        this.robot = robot;
        this.paths = new PathsAndPoses(robot.getAlliance());
        this.commands = new AutoCommands(robot, paths);
    }

    public Command simpleShootDrive(){
        robot.getFollower().setPose(PathsAndPoses.startFacingUpHive);
        return sequential(
                robot.getArms().setArmUpCommand(),
                commands.timedShoot(15000),
                robot.getDrivetrain().manualArcadeCommand(()->-0.5,()->0)
                        .raceWith(waitMs(2000))
        );
    }

    public Command waitSimpleShootDrive(){
        robot.getFollower().setPose(PathsAndPoses.startFacingDownHive);
        return sequential(
                robot.getArms().setArmUpCommand(),
                waitMs(6000),
                commands.timedShoot(15000),
                robot.getDrivetrain().manualArcadeCommand(()->-0.5,()->0)
                        .raceWith(waitMs(2000))
        );
    }

    public Command shootPark(){
        robot.getFollower().setPose(PathsAndPoses.startFacingUpHive);
        return sequential(
                robot.getArms().setArmUpCommand(),
                commands.timedShoot(10000),
                commands.followPath(paths.startShootToPark())
        );
    }

    public Command shootPickup() {
        robot.getFollower().setPose(PathsAndPoses.startFacingUpHive);
        return sequential(
                robot.getArms().setArmUpCommand(),
                commands.timedShoot(10000),
                commands.followPath(paths.startToGardenLineup()),
                commands.intakePath(paths.gardenPickup()),
                commands.timedIntake(500)
        );
    }

    public Command shootPickupPark(){
        robot.getFollower().setPose(PathsAndPoses.startFacingUpHive);
        return sequential(
                robot.getArms().setArmUpCommand(),
                commands.timedShoot(10000),
                commands.followPath(paths.startToGardenLineup()),
                commands.intakePath(paths.gardenPickup()),
                commands.timedIntake(500),
                commands.followPath(paths.gardenToPark())
        );
    }

    public Command full2CycleAuto() {
        robot.getFollower().setPose(PathsAndPoses.startFacingUpHive);
        return sequential(
                robot.getArms().setArmUpCommand(),                       // get the arms out of the way
                commands.timedShoot(8000),                                      // shoot for 5 sec
                commands.followPathTimeout(paths.startToGardenLineup(),2),  // go to the garden lineup
                commands.intakePathTimeout(paths.gardenPickup(),1),          // intake the balls
                commands.timedIntake(500),                                       // intake for 0.5 sec
                commands.followPathTimeout(paths.pickupBackToStart(),2),    // go back to the start
                waitMs(10*1000),                                               // wait 10 sec
                commands.followPathTimeout(paths.StartToTurnSpot(),3),       // go to the turn spot
                commands.followPathTimeout(paths.turnSpotToShoot2(),1),      // go to the shoot spot
                commands.timedShoot(5000),                                       // shoot for 5 sec
                commands.intakePathTimeout(paths.shoot2ToPark(),3)           // Park
        );
    }

    public Command waitFarShootPark(){
        robot.getFollower().setPose(PathsAndPoses.startFacingDownHive);
        return sequential(
                robot.getArms().setArmUpCommand(),
                waitMs(8000),
                robot.setupShoot(),
                waitMs(2000),
                commands.timedShoot(10000),
                commands.followPath(paths.waitShootPark())
        );
    }

    public Command waitFarShootPickup(){
        robot.getFollower().setPose(PathsAndPoses.startFacingDownHive);
        return sequential(
                robot.getArms().setArmUpCommand(),
                waitMs(8000),
                robot.setupShoot(),
                waitMs(2000),
                commands.timedShoot(8000),
                commands.followPath(paths.farShootToPickup()),
                commands.intakePath(paths.gardenPickup()),
                commands.timedIntake(500)
        );
    }

    public Command waitFarShootPickupPark(){
        robot.getFollower().setPose(PathsAndPoses.startFacingDownHive);
        return sequential(
                robot.getArms().setArmUpCommand(),
                waitMs(8000),
                robot.setupShoot(),
                waitMs(2000),
                commands.timedShoot(8000),
                commands.followPath(paths.farShootToPickup()),
                commands.intakePath(paths.gardenPickup()),
                commands.timedIntake(500),
                commands.followPath(paths.gardenToPark())
        );
    }





}
