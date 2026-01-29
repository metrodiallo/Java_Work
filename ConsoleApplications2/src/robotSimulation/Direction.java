package robotSimulation;

import java.util.Random;

public enum Direction {
    NORTH, EAST, SOUTH, WEST;

    private static final Direction[] VALUES = values();
    private static final int SIZE = VALUES.length;
    private static final Random RANDOM = new Random();

    // Random direction
    public static Direction getRandomDirection() {
        return VALUES[RANDOM.nextInt(SIZE)];
    }

    // Next direction clockwise
    public Direction getNextDirection() {
        return VALUES[(this.ordinal() + 1) % SIZE];
    }
}
