package org.nknsd.teamcode.programs.tests.thisYear;

import org.nknsd.teamcode.components.handlers.odometry.AbsolutePosition;
import org.nknsd.teamcode.components.handlers.odometry.CameraFlowFuser;
import org.nknsd.teamcode.components.handlers.odometry.FlowSensorTargeter;
import org.nknsd.teamcode.components.sensors.AprilTagSensor3d;
import org.nknsd.teamcode.components.sensors.FlowSensor;
import org.nknsd.teamcode.frameworks.NKNComponent;
import org.nknsd.teamcode.frameworks.NKNProgram;

import java.util.List;

public class FlowTargetingTest extends NKNProgram {

    @Override
    public void createComponents(List<NKNComponent> components, List<NKNComponent> telemetryEnabled) {
        FlowSensor flowSensor = new FlowSensor("flowSens");
        components.add(flowSensor);
        telemetryEnabled.add(flowSensor);

        AbsolutePosition absolutePosition = new AbsolutePosition(flowSensor);
        components.add(absolutePosition);

        AprilTagSensor3d aprilTagSensor3d = new AprilTagSensor3d();
        components.add(aprilTagSensor3d);

        CameraFlowFuser cameraFlowFuser = new CameraFlowFuser(0, 0, 0, absolutePosition, aprilTagSensor3d);
        components.add(cameraFlowFuser);

        FlowSensorTargeter flowSensorTargeter = new FlowSensorTargeter(true);
        flowSensorTargeter.link(cameraFlowFuser);
        components.add(flowSensorTargeter);
        telemetryEnabled.add(flowSensorTargeter);


    }
}
