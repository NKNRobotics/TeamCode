package org.nknsd.teamcode.components.handlers.intakeTurret;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.nknsd.teamcode.frameworks.NKNComponent;

public class IntakeHandler implements NKNComponent {

    private DcMotor intakeMotor;
    private final double power = .5;

    //Remember, don't be stupid. Back intake servos have been disabled
    //since they aren't on the robot yet!
    private Servo intakeBase1;
    private Servo intakeBase2;
    private CRServo intakeSpin1;
    private CRServo intakeSpin2;


    //Remember, don't be stupid. Back intake servos have been disabled
    //since they aren't on the robot yet!
    @Override
    public boolean init(Telemetry telemetry, HardwareMap hardwareMap, Gamepad gamepad1, Gamepad gamepad2) {
        intakeMotor = hardwareMap.dcMotor.get("intake");
        intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);
//        intakeBase1 = hardwareMap.servo.get("intakeBase1");
//        intakeBase2 = hardwareMap.servo.get("intakeBase2");
//        intakeSpin1 = hardwareMap.crservo.get("intakeSpin1");
//        intakeSpin2 = hardwareMap.crservo.get("intakeSpin2");
//        intakeSpin1.setDirection(DcMotorSimple.Direction.REVERSE);

        startBackIntake(false);
        intakeMotor.setPower(0);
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
        telemetry.addData("Intake forward ", intakeForward);
    }

    private boolean intakeForward = true;

    //this is made kinda poorly (start intake and reverse intake).
    //We should probably just have an startIntake(bool forward) and stopIntake()
    public void startIntake(boolean start) {
        if (start) {
            if (intakeForward) {
                intakeMotor.setPower(power);
            } else {
                intakeMotor.setPower(-power);
            }
        } else {
            intakeMotor.setPower(0);
        }
    }
    public void reverseIntake(boolean reverse) {
        intakeForward = reverse;
        if (intakeMotor.getPower() != 0) {
            startIntake(true);
        }
    }

    //Remember, don't be stupid. Back intake servos have been disabled
    //since they aren't on the robot yet!
    boolean backIntakeOn = false;
    public void startBackIntake(boolean start){
        if(start){
            backIntakeOn = true;
//            intakeBase1.setPosition(0.5);
//            intakeBase2.setPosition(0.5);
//            intakeSpin1.setPower(0.5);
//            intakeSpin2.setPower(0.5);
        } else {
            backIntakeOn = false;
//            intakeBase1.setPosition(0);
//            intakeBase2.setPosition(0);
//            intakeSpin1.setPower(0);
//            intakeSpin2.setPower(0);
        }
    }

    public boolean isReversed() {
        return intakeForward;
    }

    public boolean intakeRunning() {
        return intakeMotor.getPower() != 0 || backIntakeOn;
    }
    public boolean backIntakeRunning(){
        return backIntakeOn;
    }
}