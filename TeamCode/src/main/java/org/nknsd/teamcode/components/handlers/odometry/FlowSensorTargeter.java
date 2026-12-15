package org.nknsd.teamcode.components.handlers.odometry;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.nknsd.teamcode.components.utility.DoublePoint;
import org.nknsd.teamcode.frameworks.NKNComponent;

public class FlowSensorTargeter implements NKNComponent {

    private CameraFlowFuser cameraFlowFuser;

    private DoublePoint targetBasket;
    private final  boolean allianceRed;

    public FlowSensorTargeter(boolean allianceRed) {
        this.allianceRed = allianceRed;
    }
    @Override
    public boolean init(Telemetry telemetry, HardwareMap hardwareMap, Gamepad gamepad1, Gamepad gamepad2) {
        targetBasket = FieldPositions.FRONT_HIVE.getFieldPosition();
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
        telemetry.addData("currentRotationTarget", targetTurretRotation());
    }

    /**
     * do NOT give it a target that is not a basket. It will start targeting towards that.
     * @param basket the target basket. From FieldPositions
     */
    public void setTargetBasket(FieldPositions basket){
        if(allianceRed){
            targetBasket = basket.getFieldPosition();
        } else {
            DoublePoint doublePoint = basket.getFieldPosition();
            doublePoint.setX(144 - doublePoint.getX());
            targetBasket = doublePoint;
        }
    }

    public double targetTurretRotation(){
        DoublePoint positionDiff = new DoublePoint(targetBasket.getX() - cameraFlowFuser.getDoublePosition()[0], targetBasket.getY() - cameraFlowFuser.getDoublePosition()[1]);

        return Math.atan(positionDiff.getY() / positionDiff.getX()) - cameraFlowFuser.getDoublePosition()[2];
    }

    public void link(CameraFlowFuser cameraFlowFuser){
        this.cameraFlowFuser = cameraFlowFuser;
    }
}
