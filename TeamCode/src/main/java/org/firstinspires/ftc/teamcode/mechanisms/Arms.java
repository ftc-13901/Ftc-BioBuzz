package org.firstinspires.ftc.teamcode.mechanisms;

import static com.pedropathing.ivy.commands.Commands.waitMs;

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
    private void toggle(){
        if (leftArm.getPosition() > 0.5 || rightArm.getPosition() > 0.5){
            setArmUp();
        } else{
            setArmDown();
        }
    }

    public double getPosition(){
        return leftArm.getPosition();
    }

    public Command toggleCommand(){
        return infinite(this::toggle).raceWith(waitMs(1500)).then(stopArmsCommand());
    }

    public Command setArmUpCommand(){

        return infinite(this::setArmUp).raceWith(waitMs(1500)).then(stopArmsCommand());
    }
    public Command setArmDownCommand(){

        return infinite(this::setArmDown).raceWith(waitMs(1500)).then(stopArmsCommand());
    }
    public Command setArmPosCommand(double pos){

        return infinite(()->setArmPos(pos)).raceWith(waitMs(1500)).then(stopArmsCommand());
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
