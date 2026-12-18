package org.nknsd.teamcode.components.handlers.odometry;

import org.nknsd.teamcode.components.utility.DoublePoint;

/**
 * ALL values of FieldPositions refer to the location of that element on the RED side
 * with the (0, 0) position being the red audience corner of the field
 */
public enum FieldPositions {
    FRONT_HIVE(new DoublePoint(60, 60)),
    BACK_HIVE(new DoublePoint(60, 84)),
    FRONT_LAUNCH(new DoublePoint(48, 24)),
    BACK_LAUNCH(new DoublePoint(48, 96)),
    PARK_FRONT(new DoublePoint(0, 0)),
    PARK_BACK(new DoublePoint(0, 0)),
    BACK_HALL(new DoublePoint(0, 0)),
    FRONT_HALL(new DoublePoint(0, 0)),
    FRONT_FAR_FLOWER(new DoublePoint(0, 0)),
    FRONT_NEAR_FLOWER(new DoublePoint(0, 0)),
    BACK_NEAR_FLOWER(new DoublePoint(0, 0)),
    BACK_FAR_FLOWER(new DoublePoint(0, 0));

    private final DoublePoint fieldPosition;

    FieldPositions(DoublePoint fieldPosition) {this.fieldPosition = fieldPosition;}

    public DoublePoint getFieldPosition(){return fieldPosition;}

    /**
     * if we are on the blue team, we subtract all values from 144
     * @param redSide "Is the field position on the red side"
     * @return field position of the thing
     */
    public DoublePoint getFieldPosition(boolean redSide){
        if(redSide){
            return fieldPosition;
        } else {
            fieldPosition.setX(144 - fieldPosition.getX());
            fieldPosition.setY(144 - fieldPosition.getY());
        }
        return fieldPosition;
    }

}
