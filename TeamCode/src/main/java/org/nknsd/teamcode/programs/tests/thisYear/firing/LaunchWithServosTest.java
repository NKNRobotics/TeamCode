package org.nknsd.teamcode.programs.tests.thisYear.firing;

import androidx.core.math.MathUtils;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.nknsd.teamcode.components.handlers.intakeTurret.ConveyorHandler;
import org.nknsd.teamcode.components.handlers.launch.Ball;
import org.nknsd.teamcode.components.handlers.launch.LaunchHandler;
import org.nknsd.teamcode.components.handlers.launch.LaunchSizingHandler;
import org.nknsd.teamcode.components.utility.StateMachine;
import org.nknsd.teamcode.frameworks.NKNComponent;
import org.nknsd.teamcode.frameworks.NKNProgram;

import java.util.List;

@TeleOp(name = "Launch with SERVOS Test", group = "Tests")
public class LaunchWithServosTest extends NKNProgram {

    static class LaunchState extends StateMachine.State {

        final LaunchHandler launchHandler;
        final LaunchSizingHandler servoHandler;
        final ConveyorHandler conveyorHandler;
        final int ticks;
        final int timeMS;
        final String callNext;
        final Ball ball;

        LaunchState(LaunchHandler launchHandler, LaunchSizingHandler servoHandler, ConveyorHandler conveyorHandler, int ticks, int timeMS, String callNext, Ball ball) {
            this.launchHandler = launchHandler;
            this.servoHandler = servoHandler;
            this.conveyorHandler = conveyorHandler;
            this.ticks = ticks;
            this.timeMS = timeMS;
            this.callNext = callNext;
            this.ball = ball;
        }

        @Override
        protected void run(ElapsedTime runtime, Telemetry telemetry) {
            if (runtime.milliseconds() - startTimeMS >= timeMS) {
                StateMachine.INSTANCE.stopState(name);
            }
        }

        @Override
        protected void started() {
            launchHandler.setTargetTicks(ticks);
            launchHandler.setEnabled(true);
            servoHandler.setLaunchSpacing(ball);
            launchHandler.setLaunchAngle(0);
            conveyorHandler.startUp(1);
        }

        @Override
        protected void stopped() {
            StateMachine.INSTANCE.startState(callNext);
        }
    }

    @Override
    public void createComponents(List<NKNComponent> components, List<NKNComponent> telemetryEnabled) {
        LaunchHandler launchHandler = new LaunchHandler(0.95, 1.05);
        components.add(launchHandler);
        telemetryEnabled.add(launchHandler);

        LaunchSizingHandler servoHandler = new LaunchSizingHandler();
        components.add(servoHandler);
        telemetryEnabled.add(servoHandler);

        ConveyorHandler convayerHandler = new ConveyorHandler();
        components.add(convayerHandler);
        telemetryEnabled.add(convayerHandler);

        components.add(StateMachine.INSTANCE);
        telemetryEnabled.add(StateMachine.INSTANCE);

        StateMachine.INSTANCE.addState("pollen", new LaunchState(launchHandler, servoHandler, convayerHandler, 1800, 6000, "none2", Ball.POLLEN));
        StateMachine.INSTANCE.addState("none2", new LaunchState(launchHandler, servoHandler, convayerHandler, 1800, 6000, "nectar", Ball.NONE));
        StateMachine.INSTANCE.addState("nectar", new LaunchState(launchHandler, servoHandler, convayerHandler, 2500, 6000, "none", Ball.NECTAR));
        StateMachine.INSTANCE.addState("none", new LaunchState(launchHandler, servoHandler, convayerHandler, 1800, 6000, "pollen", Ball.NONE));
        StateMachine.INSTANCE.startState("none");
    }
}
