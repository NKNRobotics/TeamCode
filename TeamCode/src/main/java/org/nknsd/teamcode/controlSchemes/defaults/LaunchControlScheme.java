package org.nknsd.teamcode.controlSchemes.defaults;

import org.nknsd.teamcode.components.handlers.gamepad.GamePadHandler;
import org.nknsd.teamcode.frameworks.NKNControlScheme;

import java.util.concurrent.Callable;

public class LaunchControlScheme extends NKNControlScheme {
    private boolean pollenLaunchDelay = false;
    public Callable<Boolean> startLaunch(){
        return new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                boolean button = GamePadHandler.GamepadButtons.Y.detect(gamePadHandler.getGamePad2());
                if(!pollenLaunchDelay) {
                    pollenLaunchDelay = true;
                    return button;
                } else if (!button){
                    pollenLaunchDelay = false;
                }
                return false;
            }
        };
    }

    private boolean nectarLaunchDelay = false;
    public Callable<Boolean> startNectarLaunch(){
        return new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                boolean button = GamePadHandler.GamepadButtons.X.detect(gamePadHandler.getGamePad2());
                if(!nectarLaunchDelay){
                    nectarLaunchDelay = true;
                    return button;
                } else if (!button){
                    nectarLaunchDelay = false;
                }
                return false;
            }
        };
    }

    private boolean activelyLaunching;
    public Callable<Boolean> stopLaunch(){
        return new Callable<Boolean>() {
            @Override
            public Boolean call() throws Exception {
                boolean button = GamePadHandler.GamepadButtons.Y.detect((gamePadHandler.getGamePad2())) || GamePadHandler.GamepadButtons.X.detect(gamePadHandler.getGamePad2());
                if(!activelyLaunching && button){
                    activelyLaunching = true;
                } else if (activelyLaunching && !button){
                    activelyLaunching = false;
                    return true;
                }
                return false;
            }
        };
    }
//    public Callable<Boolean> startConveyor(){
//        return new Callable<Boolean>() {
//            @Override
//            public Boolean call() throws Exception {
//                return GamePadHandler.GamepadButtons.DPAD_UP.detect(gamePadHandler.getGamePad2());
//            }
//        };
//    }
//    public Callable<Boolean> reverseConveyor(){
//        return new Callable<Boolean>() {
//            @Override
//            public Boolean call() throws Exception {
//                return GamePadHandler.GamepadButtons.DPAD_DOWN.detect(gamePadHandler.getGamePad2());
//            }
//        };
//    }
//    public Callable<Boolean> stopConveyor(){
//        return new Callable<Boolean>() {
//            @Override
//            public Boolean call() throws Exception {
//                return GamePadHandler.GamepadButtons.DPAD_LEFT.detect(gamePadHandler.getGamePad2());
//            }
//        };
//    }

}
