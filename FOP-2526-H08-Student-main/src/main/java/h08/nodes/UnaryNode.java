package h08.nodes;

import h08.functions.MyDoubleFunction;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A node that applies a unary MyDoubleFunction to one operand.
 */
public class UnaryNode implements Node {

    private final MyDoubleFunction function;
    private final Node operand;

    /**
     * @param function the function to be applied to the one operand
     * @param operand  the single operand
     */
    public UnaryNode(MyDoubleFunction function, Node operand) {
        this.function = function;
        this.operand = operand;
    }

    @StudentImplementationRequired("H8.5.1")
    @Override
    public double evaluate() {
        return function.apply(operand.evaluate());
    }
}
