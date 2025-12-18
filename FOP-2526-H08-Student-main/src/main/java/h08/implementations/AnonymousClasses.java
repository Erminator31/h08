package h08.implementations;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import static org.tudalgo.algoutils.student.Student.crash;

/**
 * Implementations of functional interfaces using anonymous classes
 */
@SuppressWarnings({"Convert2Lambda", "unused", "RedundantSuppression"})
public final class AnonymousClasses {

    @DoNotTouch
    private AnonymousClasses() {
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
     * @return MyDoubleBiFunction implementation for x-y
     */
    @StudentImplementationRequired("H8.3.2")
    public static Object sub() {
        // TODO H8.3.2 - change return type to MyDoubleBiFunction
        return crash("H8.3.2");
    }
}
