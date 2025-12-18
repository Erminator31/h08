package h08.implementations;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import static org.tudalgo.algoutils.student.Student.crash;

/**
 * Implementations of functional interfaces using lambdas
 */
@SuppressWarnings({"CodeBlock2Expr", "unused", "RedundantSuppression"})
public final class Lambdas {

    @DoNotTouch
    private Lambdas() {
        // do not instantiate helper class
    }

    /**
     * @return MyDoubleFunction implementation for x^2
     */
    @StudentImplementationRequired("H8.2.2")
    public static Object sqr() {
        // TODO H8.2.2 - change return type to MyDoubleFunction
        return crash("H8.2.2");
    }

    /**
     * @return MyDoubleFunction implementation for x-y
     */
    @StudentImplementationRequired("H8.3.2")
    public static Object sub() {
        // TODO H8.3.2 - change return type to MyDoubleBiFunction
        return crash("H8.3.2");
    }

    /**
     * @return MyDoubleArrayFunction implementation for x_0 * ... * x_n
     */
    @StudentImplementationRequired("H8.4.2")
    public static Object prod() {
        // TODO H8.4.2 - change return type to MyDoubleArrayFunction
        return crash("H8.4.2");
    }
}
