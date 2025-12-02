package one.parttwo;

import one.parttwo.solutionstate.model.DialInstruction;
import one.parttwo.solutionstate.SolutionState;

import java.util.List;
import java.util.Optional;

public class Part2Solution {
    public static int solveFor(int startPosition, List<String> instructionsAsStrings) {
        var instructions = toInstructions(instructionsAsStrings);

        return instructions.stream()
                .reduce(
                        new SolutionState(startPosition, 0),
                        SolutionState::calculateNext,
                        SolutionState::combineForReduceFunction
                )
                .numberOfZeros();
    }

    private static List<DialInstruction> toInstructions(List<String> instructionsAsString) {
        return instructionsAsString.stream()
                .map(DialInstruction::fromString)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .toList();
    }
}