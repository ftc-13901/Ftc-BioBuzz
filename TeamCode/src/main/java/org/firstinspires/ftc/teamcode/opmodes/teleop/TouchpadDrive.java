package org.firstinspires.ftc.teamcode.opmodes.teleop;

import org.firstinspires.ftc.teamcode.mechanisms.touchpad.Touchpad;
import org.firstinspires.ftc.teamcode.robot.ZeliaRobot;
import dev.nextftc.robot.opmode.NextTeleop;

@NextTeleop(name = "2 Controllers - Touchpad", group = "Touchpad")
public class TouchpadDrive extends BaseTeleOp {
    // Required constructor so NextFTC's scanner can inject your robot instance
    public TouchpadDrive(ZeliaRobot robot) {
        super(robot);
        // Add or override only the bindings/settings that differ for this TeleOp
    }
    @Override
    public void start() {
        robot.startDriveTouchpad(touchpad,gamepad2);
    }
}
