package org.firstinspires.ftc.teamcode.opmodes.teleop;

import org.firstinspires.ftc.teamcode.robot.ZeliaRobot;
import dev.nextftc.robot.opmode.NextTeleop;

@NextTeleop(name = "2 Controllers - Field Oriented", group = "Joysticks")
public class TeleopFieldOriented extends BaseTeleOp {
    // Required constructor so NextFTC's scanner can inject your robot instance
    public TeleopFieldOriented(ZeliaRobot robot) {
        super(robot);
        // Add or override only the bindings/settings that differ for this TeleOp
    }
    @Override
    public void start() {
        robot.startDriveFieldOriented(gamepad2);
    }
}
