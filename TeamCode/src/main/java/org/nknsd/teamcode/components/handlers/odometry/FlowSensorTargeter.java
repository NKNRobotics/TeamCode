package org.nknsd.teamcode.components.handlers.odometry;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.nknsd.teamcode.components.utility.DoublePoint;
import org.nknsd.teamcode.frameworks.NKNComponent;

public class FlowSensorTargeter implements NKNComponent {

    private CameraFlowFuser cameraFlowFuser;

    private DoublePoint targetBasket;
    private final boolean allianceRed;

    public FlowSensorTargeter(boolean allianceRed) {
        this.allianceRed = allianceRed;
    }
    @Override
    public boolean init(Telemetry telemetry, HardwareMap hardwareMap, Gamepad gamepad1, Gamepad gamepad2) {
        setTargetBasket(FieldPositions.FRONT_HIVE);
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
        targetBasket = basket.getFieldPosition(allianceRed);
    }

    public double targetTurretRotation(){
        DoublePoint positionDiff = new DoublePoint(targetBasket.getX() - cameraFlowFuser.getDoublePosition()[0], targetBasket.getY() - cameraFlowFuser.getDoublePosition()[1]);

        return Math.atan(positionDiff.getY() / positionDiff.getX()) - cameraFlowFuser.getDoublePosition()[2];
    }

    public double hiveGroundDistance(){
        double x = targetBasket.getX() - cameraFlowFuser.getDoublePosition()[0];
        double y = targetBasket.getY() - cameraFlowFuser.getDoublePosition()[1];

        return Math.sqrt((x * x) + (y * y));
    }

    double launchHeightInches = 16;
    //hiveHeight represents the height of the lower opening on the hive (it is assumed that the hive is facing upwards).
    double hiveHeight = 54;
    public double hiveAngle(){
        double height = hiveHeight - launchHeightInches;
        double distance = hiveGroundDistance();

        return Math.atan(height / distance);
    }

    public void link(CameraFlowFuser cameraFlowFuser){
        this.cameraFlowFuser = cameraFlowFuser;
    }
}
