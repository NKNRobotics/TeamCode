package org.nknsd.teamcode.programs.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.nknsd.teamcode.autoStates.AutoSimpleLaunchState;
import org.nknsd.teamcode.autoStates.AutoTimedForwardState;
import org.nknsd.teamcode.components.handlers.intakeTurret.ConveyorHandler;
import org.nknsd.teamcode.components.handlers.intakeTurret.IntakeHandler;
import org.nknsd.teamcode.components.handlers.intakeTurret.TurretHandler;
import org.nknsd.teamcode.components.handlers.launch.BallSorter;
import org.nknsd.teamcode.components.handlers.launch.BallSystem;
import org.nknsd.teamcode.components.handlers.launch.LaunchHandler;
import org.nknsd.teamcode.components.handlers.launch.LaunchSizingHandler;
import org.nknsd.teamcode.components.handlers.odometry.AbsolutePosition;
import org.nknsd.teamcode.components.handlers.odometry.CameraFlowFuser;
import org.nknsd.teamcode.components.motormixers.AbsolutePowerMixer;
import org.nknsd.teamcode.components.motormixers.MecanumMotorMixer;
import org.nknsd.teamcode.components.motormixers.PowerInputMixer;
import org.nknsd.teamcode.components.sensors.AprilTagSensor3d;
import org.nknsd.teamcode.components.sensors.FlowSensor;
import org.nknsd.teamcode.components.sensors.TouchSensor;
import org.nknsd.teamcode.components.utility.StateMachine;
import org.nknsd.teamcode.frameworks.NKNComponent;
import org.nknsd.teamcode.frameworks.NKNProgram;

import java.util.List;

@Autonomous(name = "Meet Two Auto Blue")
public class MeetTwoAuto extends NKNProgram {

    @Override
    public void createComponents(List<NKNComponent> components, List<NKNComponent> telemetryEnabled) {
        //stateMachine
        components.add(StateMachine.INSTANCE);
        telemetryEnabled.add(StateMachine.INSTANCE);
        //wheels
        AbsolutePowerMixer absolutePowerMixer = new AbsolutePowerMixer();
        components.add(absolutePowerMixer);
        MecanumMotorMixer mecanumMotorMixer = new MecanumMotorMixer();
        components.add(mecanumMotorMixer);
        PowerInputMixer powerInputMixer = new PowerInputMixer();
        components.add(powerInputMixer);
        powerInputMixer.link(absolutePowerMixer, mecanumMotorMixer);

        //Sensors
        TouchSensor touchSensor1 = new TouchSensor("limitSwitch1");
        TouchSensor touchSensor2 = new TouchSensor("limitSwitch2");
        components.add(touchSensor1);
        components.add(touchSensor2);
        FlowSensor flowSensor = new FlowSensor("flowSens");
        components.add(flowSensor);
        AbsolutePosition absolutePosition = new AbsolutePosition(flowSensor);
        components.add(absolutePosition);
        AprilTagSensor3d aprilTagSensor3d = new AprilTagSensor3d();
        components.add(aprilTagSensor3d);
        CameraFlowFuser cameraFlowFuser = new CameraFlowFuser(flowSensor, aprilTagSensor3d);
        components.add(cameraFlowFuser);

        //Intake
        IntakeHandler intakeHandler = new IntakeHandler();
        components.add(intakeHandler);
        telemetryEnabled.add(intakeHandler);
        ConveyorHandler conveyorHandler = new ConveyorHandler();
        components.add(conveyorHandler);
        TurretHandler turretHandler = new TurretHandler();
        components.add(turretHandler);

        //Launcher
        LaunchHandler launchHandler = new LaunchHandler(0.95, 1.05);
        components.add(launchHandler);
        BallSorter ballSorter = new BallSorter();
        ballSorter.link(touchSensor1, touchSensor2);
        components.add(ballSorter);
        LaunchSizingHandler sizingHandler = new LaunchSizingHandler();
        components.add(sizingHandler);
        BallSystem ballSystem = new BallSystem();
        ballSystem.link(conveyorHandler, intakeHandler, launchHandler, sizingHandler);

        StateMachine.INSTANCE.startAnonymous(new AutoTimedForwardState(powerInputMixer, 500,
                new AutoSimpleLaunchState(ballSystem,
                        new AutoTimedForwardState(powerInputMixer, 500))));
    }
}