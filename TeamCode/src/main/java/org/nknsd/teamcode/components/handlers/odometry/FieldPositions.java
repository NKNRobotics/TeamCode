package org.nknsd.teamcode.components.handlers.odometry;

import org.nknsd.teamcode.components.utility.DoublePoint;

/**
 * ALL values of FieldPositions refer to the location of that element on the RED side
 * with the (0, 0) position being the red audience corner of the field
 */
public enum FieldPositions {
    FRONT_HIVE(new DoublePoint(48, 72)),
    BACK_HIVE(new DoublePoint(48, 60)),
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
     * if we are on the blue team, we reflect all values
     * @param redSide
     * @return
     */
    public DoublePoint getFieldPosition(boolean redSide){
        return fieldPosition;
    }

}
