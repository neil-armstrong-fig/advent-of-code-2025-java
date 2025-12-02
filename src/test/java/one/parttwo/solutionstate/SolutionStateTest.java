package one.parttwo.solutionstate;

import one.parttwo.solutionstate.model.DialInstruction;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class SolutionStateTest {
    SolutionState target = new SolutionState(0, 0);

    @Test
    void testUnderflowZeroToZero() {
        var instructions = new DialInstruction(DialInstruction.Direction.LEFT, 100);

        var result = target.calculateNext(instructions);

        assertThat(result, equalTo(new SolutionState(0, 1)));
    }

    @Test
    void testUnderflowLargeNumberZeroToZero() {
        var instructions = new DialInstruction(DialInstruction.Direction.LEFT, 200);

        var result = target.calculateNext(instructions);

        assertThat(result, equalTo(new SolutionState(0, 2)));
    }

    @Test
    void testOverflowZeroToZero() {
        var instructions = new DialInstruction(DialInstruction.Direction.RIGHT, 100);

        var result = target.calculateNext(instructions);

        assertThat(result, equalTo(new SolutionState(0, 1)));
    }

    @Test
    void testOverflowLargeNumberZeroToZero() {
        var instructions = new DialInstruction(DialInstruction.Direction.RIGHT, 200);

        var result = target.calculateNext(instructions);

        assertThat(result, equalTo(new SolutionState(0, 2)));
    }

    @Test
    void testOverflowLargeNumber() {
        var instructions = new DialInstruction(DialInstruction.Direction.RIGHT, 201);

        var result = target.calculateNext(instructions);

        assertThat(result, equalTo(new SolutionState(1, 2)));
    }
}
