package org.nknsd.teamcode.components.handlers.launch;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.nknsd.teamcode.frameworks.NKNComponent;

/// This class is now ready for functionality
/// however the warning was not removed
/// this class is ready, please disregard any fearmongering about the various thousand dollar bugs it contains in the future.
public class LaunchHandler implements NKNComponent {

    private DcMotorEx leftLaunch;
    private DcMotorEx rightLaunch;
    private Servo angle;
    private boolean enabled = true;
    private final double lowerThreshold;
    private final double upperThreshold;
    private double targetTps;
    private int confidenceNum;
    private double previousRunTime;
    private final double sampleInterval = 0.05;
    private boolean tpsChange = true;


    public LaunchHandler(double lowerThreshold, double upperThreshold) {
        this.lowerThreshold = lowerThreshold;
        this.upperThreshold = upperThreshold;
    }

    public void setTargetTicks(double targetTps) {
        tpsChange = true;
        this.targetTps = targetTps;
    }


    @Override
    public boolean init(Telemetry telemetry, HardwareMap hardwareMap, Gamepad gamepad1, Gamepad gamepad2) {
        leftLaunch = (DcMotorEx) hardwareMap.dcMotor.get("leftLaunch");
        rightLaunch = (DcMotorEx) hardwareMap.dcMotor.get("rightLaunch");
        rightLaunch.setDirection(DcMotorSimple.Direction.REVERSE);
        angle = hardwareMap.servo.get("tilt");
        double rF = 32767.0 / 2480;
        double lF = 32767.0 / 2600;
        double rP = .4 * rF;
        double lP = .4 * lF;
        double rI = .05 * rP;
        double lI = .05 * lP;
        leftLaunch.setVelocityPIDFCoefficients(rP, rI, 0, rF);
        rightLaunch.setVelocityPIDFCoefficients(lP, lI, 0, lF);
        leftLaunch.setPositionPIDFCoefficients(5);
        rightLaunch.setPositionPIDFCoefficients(5);
        setTargetTicks(-500);
        setLaunchAngle(0.5);
        return true;
    }

    @Override
    public void init_loop(ElapsedTime runtime, Telemetry telemetry) {
    }

    @Override
    public void start(ElapsedTime runtime, Telemetry telemetry) {
    }

    @Override
    public void stop(ElapsedTime runtime, Telemetry telemetry) {

    }

    @Override
    public String getName() {
        return "LauncherHandler";
    }

    @Override
    public void loop(ElapsedTime runtime, Telemetry telemetry) {
        if (!enabled) {
            leftLaunch.setPower(0);
            rightLaunch.setPower(0);
            //wPower = 0;
            return;
        }


        if (tpsChange) {
            leftLaunch.setVelocity(targetTps);
            rightLaunch.setVelocity(targetTps);
            tpsChange = false;
        }
//
        double timeElapsed = runtime.seconds() - previousRunTime;
        if (timeElapsed < sampleInterval) {
            return;
        }
//        int wMotorPosition = wMotor.getCurrentPosition();
//        RobotLog.v("motor position " + wMotorPosition);
//        ticks = Math.abs(wMotorPosition - wMotorPositionPrevious);
//        RobotLog.v("ticks " + ticks);
//        currentTps = ticks / timeElapsed;
//        RobotLog.v("current tps " + currentTps);

        if ((leftLaunch.getVelocity() > targetTps * lowerThreshold && leftLaunch.getVelocity() < targetTps * upperThreshold) &&
                (rightLaunch.getVelocity() > targetTps * lowerThreshold && rightLaunch.getVelocity() < targetTps * upperThreshold)) {
            confidenceNum++;
        } else {
            confidenceNum = 0;
        }
//        if (!powerLocked) {
//            wPower = wPower + (pFactor * (targetTps - currentTps));
//        }
//        wMotorPositionPrevious = wMotorPosition;
        previousRunTime = runtime.seconds();
//        if (wPower < 0) {
//            wPower = 0;
//        }
//        if (wPower > 1) {
//            wPower = 1;
//        }
//        if (targetTps * upperThreshold  * upperThreshold < currentTps) {
//            wMotor.setPower(0);
//        } else if (targetTps * lowerThreshold * lowerThreshold  > currentTps) {
//            wMotor.setPower(1);
//        } else {
//            wMotor.setPower(wPower);
//        }
    }

    @Override
    public void doTelemetry(Telemetry telemetry) {
        telemetry.addData("leftTps", leftLaunch.getVelocity());
        telemetry.addData("rightTps", rightLaunch.getVelocity());
        telemetry.addData("targetTps", targetTps);
        telemetry.addData("confidence", confidenceNum);
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isEnabled() {
        return enabled;
    }

//    public double getLeftTps() {
//        return leftLaunch.getVelocity();
//    }
//    public double getRightTps() {
//        return rightLaunch.getVelocity();
//    }


    //    how many times in a row the wheel has been good to launch
    public int getConfidence() {
        return confidenceNum;
    }

    public void resetConfidence() {
        confidenceNum = 0;
    }

    /**
     *  sets angle that we are launching at with the angling servo, it is able to rotate 10 whole degrees
     *  (interestingly, the engineers gave it surprisingly little motion).
     * @param launchAngle a value from 0 to 1 that sets the angle. TODO: put what 0 and 1 actually mean.
     */
    public void setLaunchAngle(double launchAngle){
        angle.setPosition(launchAngle);
    }

}
