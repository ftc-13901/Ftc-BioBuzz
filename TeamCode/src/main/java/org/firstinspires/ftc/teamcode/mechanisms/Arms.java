package org.firstinspires.ftc.teamcode.mechanisms;

import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.RobotConstants.ArmsConstants;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;

/**
 * This is the Intake Mechanism.
 * It controls the intake roller, the left intake servo and the right intake servo.
 */
public class Arms implements Mechanism {
    public enum ArmState{ UP, DOWN, RISING, LOWERING, NONE}
    private final NextMotor arms;
    private ArmState state = ArmState.NONE;
    public ElapsedTime timer = new ElapsedTime();
    /**
     * Creates an Arms
     */
    public Arms(){
        arms = new NextMotor(ArmsConstants.armsMotorName);
        arms.setDirection(ArmsConstants.armsMotorDirection);
    }
    @Override
    public void periodic() {
        if(state == ArmState.RISING) {
            arms.setThrottle(0.5);
            if (timer.milliseconds() > 500 && Math.abs(arms.getEncoderVelocity().getBaseUnitMagnitude()) < 20) {
                arms.setThrottle(0);
                state = ArmState.UP;
            } else if (timer.milliseconds() > 3000){
                arms.setThrottle(0);
                state = ArmState.UP;
            }
        }
        else if(state == ArmState.LOWERING) {
            arms.setThrottle(-0.5);
            if (timer.milliseconds() > 500 && Math.abs(arms.getEncoderVelocity().getBaseUnitMagnitude()) < 20) {
                arms.setThrottle(0);
                state = ArmState.DOWN;
            } else if (timer.milliseconds() > 3000){
                arms.setThrottle(0);
                state = ArmState.DOWN;
            }
        }
        else if(state == ArmState.UP) {
            arms.setThrottle(0);
        }
        else if(state == ArmState.DOWN) {
            arms.setThrottle(0);
        }
        else if(state == ArmState.NONE) {
            arms.setThrottle(0);
        }
    }


    public void setState(ArmState toState){
        arms.setThrottle(0);
        state =  toState;
        timer.reset();
    }
    public void setArmUp(){
        setState(ArmState.RISING);
    }
    public double getThrottle(){
        return arms.getThrottle();
    }

    public double getVelocity(){
        return arms.getEncoderVelocity().getBaseUnitMagnitude();
    }
    public double getTimer(){
        return timer.milliseconds();
    }
    public void setArmDown(){
        setState(ArmState.LOWERING);
    }
    private void toggle(){
        if (state == ArmState.UP || state == ArmState.RISING){
            setArmDown();
        } else{
            setArmUp();
        }
    }

    public ArmState getState(){
        return state;
    }

    public Command toggleCommand(){
        return instant(this::toggle);
    }

    public Command setArmUpCommand(){

        return instant(this::setArmUp);
    }
    public Command setArmDownCommand(){

        return instant(this::setArmDown);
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
        arms.setThrottle(0);
    }


}
