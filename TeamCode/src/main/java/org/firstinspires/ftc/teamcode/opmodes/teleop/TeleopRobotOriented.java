package org.firstinspires.ftc.teamcode.opmodes.teleop;

import org.firstinspires.ftc.teamcode.robot.ZeliaRobot;
import dev.nextftc.robot.opmode.NextTeleop;

@NextTeleop(name = "2 Controllers - Robot Oriented", group = "Joysticks")
public class TeleopRobotOriented extends BaseTeleOp {
    // Required constructor so NextFTC's scanner can inject your robot instance
    public TeleopRobotOriented(ZeliaRobot robot) {
        super(robot);
        // Add or override only the bindings/settings that differ for this TeleOp
    }
    @Override
    public void start() {
        robot.startDriveRobotOriented(gamepad2);
    }
}
