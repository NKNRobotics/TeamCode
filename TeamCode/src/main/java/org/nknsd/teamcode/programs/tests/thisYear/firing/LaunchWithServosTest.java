package org.nknsd.teamcode.programs.tests.thisYear.firing;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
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
        final int power;
        final int timeMS;
        final String callNext;
        final Ball ball;

        LaunchState(LaunchHandler launchHandler, LaunchSizingHandler servoHandler, int power, int timeMS, String callNext, Ball ball) {
            this.launchHandler = launchHandler;
            this.servoHandler = servoHandler;
            this.power = power;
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
            launchHandler.setTargetTicks(power);
            launchHandler.setEnabled(true);
            servoHandler.setLaunchSpacing(ball);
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

        components.add(StateMachine.INSTANCE);
        telemetryEnabled.add(StateMachine.INSTANCE);

        StateMachine.INSTANCE.addState("pollen", new LaunchState(launchHandler, servoHandler, 0, 4000, "none2", Ball.POLLEN));
        StateMachine.INSTANCE.addState("none2", new LaunchState(launchHandler, servoHandler, 0, 4000, "nectar", Ball.NONE));
        StateMachine.INSTANCE.addState("nectar", new LaunchState(launchHandler, servoHandler, 0, 4000, "none", Ball.NECTAR));
        StateMachine.INSTANCE.addState("none", new LaunchState(launchHandler, servoHandler, 0, 4000, "pollen", Ball.NONE));
        StateMachine.INSTANCE.startState("nectar");
    }
}
