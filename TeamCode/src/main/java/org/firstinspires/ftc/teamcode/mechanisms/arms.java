package org.firstinspires.ftc.teamcode.mechanisms;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.RobotConstants.IntakeConstants;

import dev.nextftc.hardware.actuators.NextCRServo;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;

/**
 * This is the Intake Mechanism.
 * It controls the intake roller, the left intake servo and the right intake servo.
 */
public class arms implements Mechanism {
    NextServo leftArm;
    NextServo rightArm;

    /**
     * Creates an Intake
     */
    public arms(){


        leftArm = new NextServo(IntakeConstants.intakeLeftServoName);
        leftArm.setDirection(IntakeConstants.intakeLeftServoDirection);

        rightArm = new NextServo(IntakeConstants.intakeRightServoName);
        rightArm.setDirection(IntakeConstants.intakeRightServoDirection);
    }

    public void setArmPos(double pos){
        leftArm.setPosition(pos);
        rightArm.setPosition(1-pos);
    }
    public void setArmUp(){
        leftArm.setPosition(1);
        rightArm.setPosition(0);
    }
    public void setArmDown(){
        leftArm.setPosition(0);
        rightArm.setPosition(1);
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

    }

    @Override
    public void periodic() {}

}
