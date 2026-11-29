package org.nknsd.teamcode.components.handlers.launch;

public enum Ball {
    NECTAR(.75f),
    POLLEN(.55f),
    NONE(0);

    private final float servoPosition;

    Ball(float servoPosition) {
        this.servoPosition = servoPosition;
    }

    public float getServoPos() {
        return servoPosition;
    }
}
