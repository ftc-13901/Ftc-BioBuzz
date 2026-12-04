package org.firstinspires.ftc.teamcode.mechanisms;

import com.pedropathing.ivy.Command;
import org.firstinspires.ftc.teamcode.RobotConstants.ArmsConstants;

import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;

/**
 * This is the Intake Mechanism.
 * It controls the intake roller, the left intake servo and the right intake servo.
 */
public class Arms implements Mechanism {
    NextServo leftArm;
    NextServo rightArm;

    /**
     * Creates an Intake
     */
    public Arms(){
        leftArm = new NextServo(ArmsConstants.armsLeftServoName);
        leftArm.setDirection(ArmsConstants.armsLeftServoDirection);

        rightArm = new NextServo(ArmsConstants.armsRightServoName);
        rightArm.setDirection(ArmsConstants.armsRightServoDirection);
    }

    public void setArmPos(double pos){
        enable();
        leftArm.setPosition(pos);
        rightArm.setPosition(pos);
    }
    public Command setPositionCommand(double pos){
        return instant(() ->this.setArmPos(pos));
    }
    public void setArmUp(){
        enable();
        leftArm.setPosition(ArmsConstants.upPosition);
        rightArm.setPosition(ArmsConstants.upPosition);
    }
    public Command setArmUpCommand(){
        return instant(this::setArmUp);
    }

    public Command setArmDownCommand(){
        return instant(this::setArmDown);
    }
    public void setArmDown(){
        enable();
        leftArm.setPosition(ArmsConstants.downPosition);
        rightArm.setPosition(ArmsConstants.downPosition);
    }
    /**
     * Returns an instant command that stops all arm actuators.
     * This includes the left and right arm servos.
     * @return An instant command that stops the arms.
     */
    public Command stopArmsCommand(){
        return instant(this::stop);
    }

    // disables pwm
    public void stop() {
        leftArm.disable();
        rightArm.disable();
    }

    private void enable() {
        leftArm.enable();
        rightArm.enable();
    }

    @Override
    public void periodic() {}

}
