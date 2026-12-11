package org.nknsd.teamcode.components.handlers.launch;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.nknsd.teamcode.frameworks.NKNComponent;

public class LaunchSizingHandler implements NKNComponent {

    private Servo lLaunchServo;
    private Servo rLaunchServo;

    private Ball currentBall;

    public void setLaunchSpacing(Ball ballSize) {
        lLaunchServo.setPosition(ballSize.getServoPos());
        rLaunchServo.setPosition(ballSize.getServoPos());
        currentBall = ballSize;
    }

    @Override
    public boolean init(Telemetry telemetry, HardwareMap hardwareMap, Gamepad gamepad1, Gamepad gamepad2) {
        lLaunchServo = hardwareMap.servo.get("lLaunchServo");
        rLaunchServo = hardwareMap.servo.get("rLaunchServo");
        lLaunchServo.setDirection(Servo.Direction.REVERSE);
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
