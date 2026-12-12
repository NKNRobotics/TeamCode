package org.nknsd.teamcode.components.handlers.launch;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PwmControl;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.nknsd.teamcode.frameworks.NKNComponent;

public class LaunchSizingHandler implements NKNComponent {

    private Servo lLaunchServo;
    private Servo rLaunchServo;

    private float lMin = .05f, lMax = .5f;
    private float rMin = .05f, rMax = .50f;

    private Ball currentBall;

    public void setLaunchSpacing(Ball ballSize) {
        setDirectPos(ballSize.getServoPos());
        currentBall = ballSize;
    }

    public void setDirectPos(float pos) {
        lLaunchServo.setPosition(pos/2);
        rLaunchServo.setPosition(.5f + pos/2);
//        lLaunchServo.setPosition(Range.scale(pos,0,1,lMin,lMax));
//        rLaunchServo.setPosition(Range.scale(pos,0,1,rMin,rMax));
//        rLaunchServo.setPosition(pos);
    }

    @Override
    public boolean init(Telemetry telemetry, HardwareMap hardwareMap, Gamepad gamepad1, Gamepad gamepad2) {
        lLaunchServo = hardwareMap.servo.get("lLaunchServo");
        rLaunchServo = hardwareMap.servo.get("rLaunchServo");
        lLaunchServo.setDirection(Servo.Direction.REVERSE);
        ((PwmControl) lLaunchServo).setPwmRange(new PwmControl.PwmRange(500, 2500));
        ((PwmControl) rLaunchServo).setPwmRange(new PwmControl.PwmRange(500, 2500));
//        lLaunchServo.setDirection(Servo.Direction.REVERSE);
        setLaunchSpacing(Ball.NONE);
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
        return "";
    }

    @Override
    public void loop(ElapsedTime runtime, Telemetry telemetry) {

    }

    @Override
    public void doTelemetry(Telemetry telemetry) {
        telemetry.addData("left servo pos", lLaunchServo.getPosition());
        telemetry.addData("right servo pos", rLaunchServo.getPosition());
        telemetry.addData("currently launching ", currentBall);
    }
}
