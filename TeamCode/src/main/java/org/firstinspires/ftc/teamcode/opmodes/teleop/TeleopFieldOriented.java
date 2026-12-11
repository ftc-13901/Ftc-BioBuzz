package org.firstinspires.ftc.teamcode.opmodes.teleop;

import org.firstinspires.ftc.teamcode.robot.ZeliaRobot;
import dev.nextftc.robot.opmode.NextTeleop;

@NextTeleop(name = "2 Controllers - Field Oriented", group = "Joysticks")
public class TeleopFieldOriented extends BaseTeleOp {

    public TeleopFieldOriented(ZeliaRobot robot) {
        super(robot);
    }

    @Override
    public void start() {
        super.start(); // Sets up gamepads, robot.init(), and all shared button bindings

        // Set the drive mode specific to this OpMode
        robot.startDriveFieldOriented(gamepad2);
    }
}
