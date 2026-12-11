package org.nknsd.teamcode.components.handlers.intakeTurret;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.nknsd.teamcode.frameworks.NKNComponent;

public class ConveyorHandler implements NKNComponent {
    private CRServo lServo;
    private CRServo rServo;
    private final double servoPower = .9;

    @Override
    public boolean init(Telemetry telemetry, HardwareMap hardwareMap, Gamepad gamepad1, Gamepad gamepad2) {
        lServo = hardwareMap.crservo.get("lLift");
        rServo = hardwareMap.crservo.get("rLift");
        //rServo.setDirection(DcMotorSimple.Direction.REVERSE);
        lServo.setDirection(DcMotorSimple.Direction.REVERSE);
        lServo.setPower(0);
        rServo.setPower(0);
        return true;
    }

    public void startUp(double power) {
        lServo.setPower(power);
        rServo.setPower(power);
    }

    public void stopTransfer() {
        lServo.setPower(0);
        rServo.setPower(0);
    }

    public void startDown(double power) {
        lServo.setPower(-power);
        rServo.setPower(-power);
    }

    @Override
    public void init_loop(ElapsedTime runtime, Telemetry telemetry) {

    }

    @Override
    public void start(ElapsedTime runtime, Telemetry telemetry) {
        startUp(1);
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
        if (lServo.getPower() > 0) {
            telemetry.addLine("conveyor up");
        } else if (lServo.getPower() < 0) {
            telemetry.addLine("conveyor down");
        } else {
            telemetry.addLine("conveyor stopped");
        }
    }
}
