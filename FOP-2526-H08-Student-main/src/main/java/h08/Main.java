package h08;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;
import org.tudalgo.algoutils.student.test.StudentTestUtils;

import static org.tudalgo.algoutils.student.Student.crash;

/**
 * Main entry point in executing the program.
 */
public class Main {

    /**
     * Main entry point in executing the program.
     *
     * @param args program arguments, currently ignored
     */
    public static void main(String[] args) {
        sanityChecks();
        StudentTestUtils.printTestResults();
    }

    /**
     * Test student's implementation
     */
    @StudentImplementationRequired("H8.8")
    public static void sanityChecks() {
        // TODO H8.8 testing
        crash("H8.8");
    }

    /**
     * Tests if the two supplied doubles are equal (with precision 0.0001).
     * If they are, the method returns normally.
     * If they are not equal, the method terminates the program printing the two values.
     *
     * @param expected the double value the result is expected to be
     * @param actual   the actually computed value to be tested
     */
    @DoNotTouch
    private static void testDoubleEquals(double expected, double actual) {
        double epsilon = 0.0001;
        StudentTestUtils.testWithinRange(expected - epsilon, expected + epsilon, actual);
    }

}
