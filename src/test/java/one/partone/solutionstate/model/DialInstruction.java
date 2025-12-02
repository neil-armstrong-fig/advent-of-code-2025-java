package one.partone.solutionstate.model;

import java.util.Optional;

public record DialInstruction(Direction direction, int amount) {
    public int moveFromPosition(int currentDialPosition) {
        var rawPosition = this.direction == Direction.LEFT
                ? currentDialPosition - this.amount
                : currentDialPosition + this.amount;

        if (rawPosition < 0) {
            var newValue = 100 + (rawPosition % 100);
            return newValue == 100 ? 0 : newValue;
        }

        if (rawPosition > 99) {
            return rawPosition % 100;
        }

        return rawPosition;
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
