package org.firstinspires.ftc.teamcode.mechanisms;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.RobotConstants;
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
     * Creates an Arms
     */
    public Arms(){
        leftArm = new NextServo(ArmsConstants.armsLeftServoName);
        leftArm.setDirection(ArmsConstants.armsLeftServoDirection);
        rightArm = new NextServo(ArmsConstants.armsRightServoName);
        rightArm.setDirection(ArmsConstants.armsRightServoDirection);
    }

    public void setArmPos(double pos){
        this.enable();
        leftArm.setPosition(pos);
        rightArm.setPosition(pos);
    }
    public void setArmUp(){
        this.enable();
        leftArm.setPosition(ArmsConstants.leftArmUpPosition);
        rightArm.setPosition(ArmsConstants.rightArmUpPosition);
    }

    public void setArmDown(){
        this.enable();
        leftArm.setPosition(ArmsConstants.leftArmDownPosition);
        rightArm.setPosition(ArmsConstants.rightArmDownPosition);
    }

    private void enable(){
        leftArm.enable();
        rightArm.enable();
    }

    public Command setArmUpCommand(){
        return instant(this::setArmUp);
    }
    public Command setArmDownCommand(){
        return instant(this::setArmDown);
    }
    public Command setArmPosCommand(double pos){
        return instant(()->setArmPos(pos));
    }
    /**
     * Returns an instant command that stops all intake actuators.
     * This includes the left and right intake servos, and the intake roller.
     * @return An instant command that sets the throttle.
     */
    public Command stopArmsCommand(){
        return instant(this::stop);
    }

    private void stop() {
        leftArm.disable();
        rightArm.disable();
    }

    @Override
    public void periodic() {}

}
