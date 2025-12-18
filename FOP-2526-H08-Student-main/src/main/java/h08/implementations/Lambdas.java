package h08.implementations;

import h08.functions.MyDoubleArrayFunction;
import h08.functions.MyDoubleBiFunction;
import h08.functions.MyDoubleFunction;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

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
    public static MyDoubleFunction sqr() {
        return x -> x * x;
    }

    /**
     * @return MyDoubleFunction implementation for x-y
     */
    @StudentImplementationRequired("H8.3.2")
    public static MyDoubleBiFunction sub() {
        return (double x, double y) -> {
            return x - y;
        };
    }

    /**
     * @return MyDoubleArrayFunction implementation for x_0 * ... * x_n
     */
    @StudentImplementationRequired("H8.4.2")
    public static MyDoubleArrayFunction prod() {
        return (double[] values) -> {
            double result = 1.0;
            for (double value : values) {
                result *= value;
            }
            return result;
        };
    }
}
