package org.nknsd.teamcode.components.handlers.launch;

public enum Ball {

   ////launch speed for nectar is
    NECTAR(.65f),
    ////launch speed for pollen is
    POLLEN(.15f),
    NONE(0);

    private final float servoPosition;

    Ball(float servoPosition) {
        this.servoPosition = servoPosition;
    }

    public float getServoPos() {
        return servoPosition;
    }
}
