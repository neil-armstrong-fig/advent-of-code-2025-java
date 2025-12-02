package one.partone.solutionstate;

import one.partone.solutionstate.model.DialInstruction;

public record SolutionState(int currentPosition, int numberOfZeros) {
    public SolutionState calculateNext(DialInstruction dialInstruction) {
        var newPosition = dialInstruction.moveFromPosition(this.currentPosition);
        var newNumberOfZeroes = newPosition == 0 ? this.numberOfZeros + 1 : this.numberOfZeros;

        return new SolutionState(newPosition, newNumberOfZeroes);
    }

    public static SolutionState combineForReduceFunction(SolutionState a, SolutionState b) {
        throw new RuntimeException("Does not work with parallelStream");
    }
}
