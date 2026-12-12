package org.nknsd.teamcode.programs.tests.thisYear.firing;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.nknsd.teamcode.components.handlers.launch.LaunchSizingHandler;
import org.nknsd.teamcode.components.utility.StateMachine;
import org.nknsd.teamcode.frameworks.NKNComponent;
import org.nknsd.teamcode.frameworks.NKNProgram;

import java.util.List;

@TeleOp(name = "sizing servo test", group = "Tests")
public class SizingServoTest extends NKNProgram {

    static class LaunchState extends StateMachine.State {

        final LaunchSizingHandler servoHandler;

        float pos = 0;

        float step = .002f ;

        double time ;

        LaunchState(LaunchSizingHandler servoHandler) {
            this.servoHandler = servoHandler;

        }

        @Override
        protected void run(ElapsedTime runtime, Telemetry telemetry) {
            if(time == 0){
                time = runtime.milliseconds();
            }
            if (runtime.milliseconds() - time >= 50) {
               pos += step;
               if (pos>=1 || pos <= 0)
                   step = -step;
               servoHandler.setDirectPos(pos);
               time = runtime.milliseconds();
            }
        }

        @Override
        protected void started() {
            time = 0;
        }

        @Override
        protected void stopped() {

        }
    }

    @Override
    public void createComponents(List<NKNComponent> components, List<NKNComponent> telemetryEnabled) {
//        LaunchHandler launchHandler = new LaunchHandler(0.95, 1.05);
//        components.add(launchHandler);
//        telemetryEnabled.add(launchHandler);

        LaunchSizingHandler servoHandler = new LaunchSizingHandler();
        components.add(servoHandler);
        telemetryEnabled.add(servoHandler);
//
//        ConveyorHandler convayerHandler = new ConveyorHandler();
//        components.add(convayerHandler);
//        telemetryEnabled.add(convayerHandler);

        components.add(StateMachine.INSTANCE);
        telemetryEnabled.add(StateMachine.INSTANCE);

        StateMachine.INSTANCE.addState("forward", new LaunchState(servoHandler));

        StateMachine.INSTANCE.startState("forward");
    }
}
