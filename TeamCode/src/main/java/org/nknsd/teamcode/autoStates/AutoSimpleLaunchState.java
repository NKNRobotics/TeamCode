package org.nknsd.teamcode.autoStates;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.nknsd.teamcode.components.handlers.launch.Ball;
import org.nknsd.teamcode.components.handlers.launch.BallSystem;
import org.nknsd.teamcode.components.utility.StateMachine;

public class AutoSimpleLaunchState extends StateMachine.State {
    private final StateMachine.State nextState;
    private final BallSystem ballSystem;
    private int launchNum = 0;

    public AutoSimpleLaunchState(BallSystem ballSystem, StateMachine.State nextState) {
        this.nextState = nextState;
        this.ballSystem = ballSystem;
    }
    public AutoSimpleLaunchState(BallSystem ballSystem){
        this.ballSystem = ballSystem;
        nextState = null;
    }

    boolean once = false;
    @Override
    protected void run(ElapsedTime runtime, Telemetry telemetry) {
        if(runtime.milliseconds() - startTimeMS > 1000 && !once){
            once = true;
            ballSystem.launchWithSizeTEMP(Ball.POLLEN);
        }
        if(runtime.milliseconds() - startTimeMS > 5000){
            StateMachine.INSTANCE.stopAnonymous(this);
        }

    }

    @Override
    protected void started() {
        ballSystem.launchWithSizeTEMP(Ball.POLLEN);
    }

    @Override
    protected void stopped() {
        if(nextState != null) {
            StateMachine.INSTANCE.startAnonymous(nextState);
        }
    }
}
