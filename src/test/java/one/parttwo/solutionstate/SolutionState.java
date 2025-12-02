package one.parttwo.solutionstate;

import one.parttwo.solutionstate.model.DialInstruction;

public record SolutionState(int currentPosition, int numberOfZeros) {
    public SolutionState calculateNext(DialInstruction dialInstruction) {
        var rawPosition = dialInstruction.moveFromPosition(this.currentPosition);

        if (rawPosition < 0) {
            return calculateUnderflowRotation(rawPosition);
        }

        if (rawPosition > 99) {
            return calculateOverflowRotation(rawPosition);
        }

        return calculateNormalRotation(rawPosition);
    }

    private SolutionState calculateUnderflowRotation(int rawPosition) {
        var newPosition = 100 + (rawPosition % 100);
        newPosition = newPosition == 100 ? 0 : newPosition;

        var numberOfTimesPassedZero = Math.abs((rawPosition - 100) / 100);
        numberOfTimesPassedZero = this.currentPosition == 0 ? numberOfTimesPassedZero - 1 : numberOfTimesPassedZero;
        numberOfTimesPassedZero = newPosition == 0 ? numberOfTimesPassedZero - 1 : numberOfTimesPassedZero;
        var numberOfZeroBumpIfOnZero = newPosition == 0 ? 1 : 0;
        var newNumberOfZeroes = this.numberOfZeros + numberOfTimesPassedZero + numberOfZeroBumpIfOnZero;

        return new SolutionState(newPosition, newNumberOfZeroes);
    }

    private SolutionState calculateOverflowRotation(int rawPosition) {
        var newPosition = rawPosition % 100;

        var numberOfTimesPassedZero = Math.abs(rawPosition / 100);
        numberOfTimesPassedZero = newPosition == 0 ? numberOfTimesPassedZero - 1 : numberOfTimesPassedZero;
        var numberOfZeroBumpIfOnZero = newPosition == 0 ? 1 : 0;
        var newNumberOfZeroes = this.numberOfZeros + numberOfTimesPassedZero + numberOfZeroBumpIfOnZero;

        return new SolutionState(newPosition, newNumberOfZeroes);
    }

    private SolutionState calculateNormalRotation(int rawPosition) {
        var numberOfZeroBumpIfOnZero = rawPosition == 0 ? 1 : 0;
        return new SolutionState(rawPosition, this.numberOfZeros + numberOfZeroBumpIfOnZero);
    }

    public static SolutionState combineForReduceFunction(SolutionState a, SolutionState b) {
        throw new RuntimeException("Does not work with parallelStream");
    }
}
