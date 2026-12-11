package org.nknsd.teamcode.components.handlers.launch.States;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.nknsd.teamcode.components.handlers.intakeTurret.ConveyorHandler;
import org.nknsd.teamcode.components.handlers.intakeTurret.IntakeHandler;
import org.nknsd.teamcode.components.handlers.launch.Ball;
import org.nknsd.teamcode.components.handlers.launch.LaunchHandler;
import org.nknsd.teamcode.components.handlers.launch.LaunchSizingHandler;
import org.nknsd.teamcode.components.utility.StateMachine;

public class LaunchSizeState extends StateMachine.State {
    private final ConveyorHandler conveyorHandler;
    private final LaunchHandler launchHandler;
    private final IntakeHandler intakeHandler;
    private final LaunchSizingHandler sizingHandler;
    private final Ball currentBall;

    private final int pollenLaunchSpeed = 1000;
    private final int nectarLaunchSpeed = 2500;
    private final int backwardsTime = 300;
    private final int waitTime = 300;
    private final int stopTime = 5000;

    public LaunchSizeState(ConveyorHandler conveyorHandler, LaunchHandler launchHandler, IntakeHandler intakeHandler, LaunchSizingHandler sizingHandler, Ball currentBall) {
        this.conveyorHandler = conveyorHandler;
        this.launchHandler = launchHandler;
        this.intakeHandler = intakeHandler;
        this.sizingHandler = sizingHandler;
        this.currentBall = currentBall;
    }

    boolean startLaunch = true;

    @Override
    protected void run(ElapsedTime runtime, Telemetry telemetry) {

        if (runtime.milliseconds() - startTimeMS > backwardsTime && startLaunch) {
            conveyorHandler.startUp(.5);
        }

        if(runtime.milliseconds() - startTimeMS > waitTime && startLaunch){
            launchHandler.setEnabled(true);
            startLaunch = false;
        }

        if (runtime.milliseconds() - startTimeMS > stopTime) {
            StateMachine.INSTANCE.stopAnonymous(this);
        }
    }

    @Override
    protected void started() {
        launchHandler.setLaunchAngle(0);
        if(currentBall == Ball.POLLEN) {
            launchHandler.setTargetTicks(pollenLaunchSpeed);
        } else {
            launchHandler.setTargetTicks(nectarLaunchSpeed);
        }
        conveyorHandler.startDown(.5);
        intakeHandler.startIntake(true);
        sizingHandler.setLaunchSpacing(currentBall);
        name = "LaunchSizeState";
    }

    @Override
    protected void stopped() {
        launchHandler.setLaunchAngle(0.5);
        launchHandler.setTargetTicks(-500);
        conveyorHandler.startUp(1);
        intakeHandler.startIntake(false);
        sizingHandler.setLaunchSpacing(Ball.NONE);
    }
}
