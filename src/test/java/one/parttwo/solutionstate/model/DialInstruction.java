package one.parttwo.solutionstate.model;

import java.util.Optional;

public record DialInstruction(Direction direction, int amount) {
    public int moveFromPosition(int currentDialPosition) {
        return this.direction == DialInstruction.Direction.LEFT
                ? currentDialPosition - amount
                : currentDialPosition + amount;
    }

    public static Optional<DialInstruction> fromString(String instructionAsString) {
        var direction = DialInstruction.Direction.fromString(instructionAsString.substring(0, 1));
        if (direction.isEmpty()) {
            return Optional.empty();
        }

        var amount = Integer.parseInt(instructionAsString.substring(1));

        return Optional.of(new DialInstruction(direction.get(), amount));
    }

    public enum Direction {
        LEFT,
        RIGHT;

        public static Optional<Direction> fromString(String asString) {
            return switch (asString) {
                case "L" -> Optional.of(LEFT);
                case "R" -> Optional.of(RIGHT);
                default -> Optional.empty();
            };
        }
    }
}
