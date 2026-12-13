package org.nknsd.teamcode.components.handlers.launch;

import org.nknsd.teamcode.components.handlers.intakeTurret.ConveyorHandler;
import org.nknsd.teamcode.components.handlers.intakeTurret.IntakeHandler;
import org.nknsd.teamcode.components.handlers.launch.States.LaunchSizeState;
import org.nknsd.teamcode.components.handlers.launch.States.MonoLaunchState;
import org.nknsd.teamcode.components.utility.StateMachine;

public class BallSystem {

    private ConveyorHandler conveyorHandler;
    private IntakeHandler intakeHandler;
    private LaunchHandler launchHandler;
    private LaunchSizingHandler sizingHandler;

    private final int confidence = 5;
    public void launchWithSizeTEMP(Ball ball){
        if(ball == Ball.NONE){

            sizingHandler.setLaunchSpacing(Ball.NONE);
            launchHandler.setTargetTicks(850);
            conveyorHandler.startUp(1);

        } else if (ball == Ball.POLLEN) {

            sizingHandler.setLaunchSpacing(Ball.POLLEN);
            launchHandler.setTargetTicks(850);
            conveyorHandler.startUp(0.4);
        } else {
            sizingHandler.setLaunchSpacing(Ball.NECTAR);
            launchHandler.setTargetTicks(2500);
            conveyorHandler.startUp(0.4);

        }
    }
    public void monoLaunch(Ball ball){
        if(!StateMachine.INSTANCE.isStateRunning("LaunchSizeState")) {
            StateMachine.INSTANCE.startAnonymous(new LaunchSizeState(conveyorHandler, launchHandler, intakeHandler, sizingHandler, ball));
        }
    }
    public void polyLaunch(){
    }

    public void launchDistance(double dist){

    }
    public void intakeToLaunch(){

    }
    public void stopConveyor(){
        conveyorHandler.startUp(0);
    }

    public void intake(){
//        StateMachine.INSTANCE.startAnonymous(new StartIntakeState(intakeHandler, conveyorHandler));
    }

    public void link(ConveyorHandler conveyorHandler, IntakeHandler intakeHandler, LaunchHandler launchHandler, LaunchSizingHandler sizingHandler){
        this.conveyorHandler = conveyorHandler;
        this.intakeHandler = intakeHandler;
        this.launchHandler = launchHandler;
        this.sizingHandler = sizingHandler;
    }
}
