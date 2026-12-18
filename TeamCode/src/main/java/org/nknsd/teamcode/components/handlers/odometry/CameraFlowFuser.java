package org.nknsd.teamcode.components.handlers.odometry;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;

import org.firstinspires.ftc.robotcore.external.matrices.GeneralMatrixF;
import org.nknsd.teamcode.components.sensors.AprilTagPosition;
import org.nknsd.teamcode.components.sensors.AprilTagSensor3d;
import org.nknsd.teamcode.components.sensors.FlowSensor;
import org.nknsd.teamcode.frameworks.NKNComponent;

public class CameraFlowFuser implements NKNComponent {

    private final static int SAMPLE_TIME_MS = 25;



    /**
     * the correct initialization code for CameraFlowFuser
     * @param adjust_x x value to adjust by in inches. (x represents the length of the field regardless of robot perspective)
     * @param adjust_y y value to adjust by in inches. (y represents the height of the field regardless of robot perspective)
     * @param adjust_h heading value to adjust by in radians.
     * @param absolutePosition absolutePosition
     * @param aprilSensor aprilTagSensor
     */
    public CameraFlowFuser(double adjust_x, double adjust_y, double adjust_h, AbsolutePosition absolutePosition, AprilTagSensor3d aprilSensor){
        posAdjustment = new SparkFunOTOS.Pose2D(adjust_x, adjust_y, adjust_h);
        this.absolutePosition = absolutePosition;
        this.aprilSensor = aprilSensor;
        currentPos = new SparkFunOTOS.Pose2D(
                (posAdjustment.x * Math.cos(posAdjustment.h) - (posAdjustment.y * Math.sin(posAdjustment.h))),
                (posAdjustment.x * Math.sin(posAdjustment.h) + (posAdjustment.y * Math.cos(posAdjustment.h))),
                posAdjustment.h);
    }

    /**
     * DEPRECATED DO NOT USE IN ANY FUTURE CLASSES.
     * @param flowSensor
     * @param aprilSensor
     */
    public CameraFlowFuser(FlowSensor flowSensor, AprilTagSensor3d aprilSensor) {
        posAdjustment = new SparkFunOTOS.Pose2D(0, 0, 0);
        this.aprilSensor = aprilSensor;
        currentPos = posAdjustment;
    }

    private SparkFunOTOS.Pose2D posAdjustment;
    //because it is a rotation, we must do rotation math! hooray. What fun.
    private SparkFunOTOS.Pose2D currentPos;
    AbsolutePosition absolutePosition;
    AprilTagSensor3d aprilSensor;

    //the tag position arrays are simply for easier access
    //they are set every loop, the values at 0 are closer to the center of the field.
    //Back refers to facing the audience, front refers to facing away from the audience.
    AprilTagPosition[] backBlue = new AprilTagPosition[4];
    AprilTagPosition[] frontBlue = new AprilTagPosition[4];
    AprilTagPosition[] backRed = new AprilTagPosition[4];
    AprilTagPosition[] frontRed = new AprilTagPosition[4];


    @Override
    public boolean init(Telemetry telemetry, HardwareMap hardwareMap, Gamepad gamepad1, Gamepad gamepad2) {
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
        getAprilTags();
        currentPos = new SparkFunOTOS.Pose2D();

    }

    @Override
    public void doTelemetry(Telemetry telemetry) {
        telemetry.addData("backBlue up: ",hiveFacingUp(backBlue));
        telemetry.addData("frontBlue up: ",hiveFacingUp(frontBlue));
        telemetry.addData("backRed up: ",hiveFacingUp(backRed));
        telemetry.addData("frontRed up: ",hiveFacingUp(frontRed));
        telemetry.addData("adjustedPosition: ", currentPos.toString());
    }

    //should be called at the start of every loop or elsewhere if needed.
    public void getAprilTags(){
        frontRed[0] = aprilSensor.getTag30();
        frontRed[1] = aprilSensor.getTag31();
        frontRed[2] = aprilSensor.getTag32();
        frontRed[3] = aprilSensor.getTag33();
        backRed[3] = aprilSensor.getTag34();
        backRed[2] = aprilSensor.getTag35();
        backRed[1] = aprilSensor.getTag36();
        backRed[0] = aprilSensor.getTag37();
        backBlue[0] = aprilSensor.getTag38();
        backBlue[1] = aprilSensor.getTag39();
        backBlue[2] = aprilSensor.getTag40();
        backBlue[3] = aprilSensor.getTag41();
        frontBlue[3] = aprilSensor.getTag42();
        frontBlue[2] = aprilSensor.getTag43();
        frontBlue[1] = aprilSensor.getTag44();
        frontBlue[0] = aprilSensor.getTag45();
    }

    private SparkFunOTOS.Pose2D getNextPosition(SparkFunOTOS.Pose2D relativePos){
        SparkFunOTOS.Pose2D position = new SparkFunOTOS.Pose2D(
                (relativePos.x * Math.cos(posAdjustment.h) - (relativePos.y * Math.sin(posAdjustment.h))),
                (relativePos.x * Math.sin(posAdjustment.h) + (relativePos.y * Math.cos(posAdjustment.h))),
                relativePos.h + posAdjustment.h);

        return position;
    }

    /**
     * literally does nothing right now. What we *want* to do is constantly adjust the pos adjustment when
     * the robot is moving with the camera in order to understand where we are on the field better.
     * Filter filter filter.
     * @return did it adjust the position or not.
     */
    public boolean autoAdjustPosition(){
        return false;
    }
    /// private version of hiveFacingUp as the public version shouldn't access the april tag positions
    ///
    /// determines if a collection of april tags are in an up or down position
    /// @param aprilTagPositions collection of april tags used to determine if a hive is "up"
    /// @return if the hive is in the up or down position
    private boolean hiveFacingUp(AprilTagPosition[] aprilTagPositions){
        //if the z value of a tag is above this, the tag is considered valid.
        int zMin = 30;
        //tracks number of "valid" tags for the hive to be facing up.
        int validTags = 0;

        for (AprilTagPosition aprilTagPosition : aprilTagPositions) {
            if (aprilTagPosition != null && aprilTagPosition.tag_Z > zMin) {
                validTags++;
            }
        }
        //if two or more tags are "valid" then it states the hive is facing up.
        return validTags >= 1;
    }

    /// determines if a given hive is facing up
    /// @param redHive is the hive you want to know about a red hive?
    /// @param frontHive is the hive facing the audience?
    /// @return
    public boolean hiveFacingUp(boolean redHive, boolean frontHive){
        if(redHive && frontHive){ return hiveFacingUp(frontRed);}
        else if(redHive){ return hiveFacingUp(backRed);}
        else if(frontHive){ return hiveFacingUp(frontBlue);}
        else { return hiveFacingUp(backBlue);}
    }


    /// @param roll roll in radians
    /// @param pitch pitch in radians
    /// @param yaw yaw in radians
    /// @return rotation matrix made from roll, pitch, and yaw
    public GeneralMatrixF findRotationMatrix(float roll, float pitch, float yaw){
        GeneralMatrixF rotationMatrix = new GeneralMatrixF(3, 3);

        double rollSin = Math.sin(roll);
        double rollCos = Math.cos(roll);
        double pitchSin = Math.sin(pitch);
        double pitchCos = Math.cos(pitch);
        double yawSin = Math.sin(yaw);
        double yawCos = Math.cos(yaw);

        rotationMatrix.put(0, 0, (float) (rollCos * pitchCos));
        rotationMatrix.put(0, 1, (float) ((rollCos * pitchSin * yawSin) - (rollSin * yawCos)));
        rotationMatrix.put(0, 2, (float) ((rollCos * pitchSin * yawCos) + (rollSin * yawSin)));
        rotationMatrix.put(1, 0, (float) (rollSin * pitchCos));
        rotationMatrix.put(1, 1, (float) ((rollSin * pitchSin * yawSin) + (rollCos * yawCos)));
        rotationMatrix.put(1, 2, (float) ((rollSin * pitchSin * yawCos) + (rollCos * yawSin)));
        rotationMatrix.put(2, 0, (float) (-pitchSin));
        rotationMatrix.put(2, 1, (float) (pitchCos * yawSin));
        rotationMatrix.put(2, 2, (float) (pitchCos * yawCos));


        return rotationMatrix;
    }

    public SparkFunOTOS.Pose2D getPosition(){
        return currentPos;
    }
    public double[] getDoublePosition(){
        double[] positions = new double[3];
        positions[0] = currentPos.x;
        positions[1] = currentPos.y;
        positions[2] = currentPos.h;
        return positions;
    }

    public SparkFunOTOS.Pose2D getVelocity(){
        return absolutePosition.getVelocity();
    }
}
