package h08;

import h08.functions.MyDoubleFunction;
import h08.implementations.AnonymousClasses;
import h08.implementations.Lambdas;
import h08.implementations.Methods;
import h08.implementations.Sqr;
import h08.nodes.Node;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;
import org.tudalgo.algoutils.student.test.StudentTestUtils;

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
        MyDoubleFunction methodFunction = Methods::sqr;
        MyDoubleFunction classFunction = new Sqr();
        MyDoubleFunction anonymousFunction = AnonymousClasses.sqr();
        MyDoubleFunction lambdaFunction = Lambdas.sqr();

        double input = 2.0;
        testDoubleEquals(4.0, methodFunction.apply(input));
        testDoubleEquals(4.0, classFunction.apply(input));
        testDoubleEquals(4.0, anonymousFunction.apply(input));
        testDoubleEquals(4.0, lambdaFunction.apply(input));

        Node heronNode = Heron.heron(() -> 0.0, () -> 0.0, () -> 3.0, () -> 0.0, () -> 3.0, () -> 4.0);
        testDoubleEquals(6.0, heronNode.evaluate());

        Node chain = MyChainedFunction.add2sqrt(() -> 4.0);
        testDoubleEquals(Math.sqrt(6.0), chain.evaluate());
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
