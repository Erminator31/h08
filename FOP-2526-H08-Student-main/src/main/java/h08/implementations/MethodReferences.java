package h08.implementations;

import h08.functions.MyDoubleFunction;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

/**
 * Implementations of functional interfaces using method references
 */
public final class MethodReferences {

    @DoNotTouch
    private MethodReferences() {
        // do not instantiate helper class
    }

    /**
     * @return MyDoubleFunction implementation for square root
     */
    @StudentCreationRequired("H8.2.2")
    public static MyDoubleFunction sqrt() {
        return Math::sqrt;
    }
}
