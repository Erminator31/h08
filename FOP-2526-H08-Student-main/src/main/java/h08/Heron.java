package h08;

import h08.functions.MyDoubleBiFunction;
import h08.nodes.BinaryNode;
import h08.nodes.Node;
import h08.nodes.UnaryNode;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * Implementation of Heron's formula
 */
public final class Heron {

    @DoNotTouch
    private Heron() {
        // do not instantiate helper class
    }

    /**
     * Creates a node that computes the Euclidean distance between point A and B.
     *
     * @param ax A's x coordinate
     * @param ay A's y coordinate
     * @param bx B's x coordinate
     * @param by B's y coordinate
     * @return a node that computes dist(A, B)
     */
    @StudentImplementationRequired("H8.6.1")
    public static Node pointDistance(Node ax, Node ay, Node bx, Node by) {
        BinaryNode dx = new BinaryNode(Methods::sub, ax, bx);
        BinaryNode dy = new BinaryNode(Methods::sub, ay, by);
        UnaryNode dxSqr = new UnaryNode(Methods::sqr, dx);
        UnaryNode dySqr = new UnaryNode(Methods::sqr, dy);
        BinaryNode sum = new BinaryNode(Double::sum, dxSqr, dySqr);
        return new UnaryNode(Math::sqrt, sum);
    }

    /**
     * Creates a node that computes half of a triangle's perimeter
     * given the lengths of all three edges.
     *
     * @param a length of first edge
     * @param b length of second edge
     * @param c length of third edge
     * @return a node that computes half of the triangle's perimeter.
     */
    @StudentImplementationRequired("H8.6.2")
    public static Node halfTrianglePerimeter(Node a, Node b, Node c) {
        BinaryNode abSum = new BinaryNode(Double::sum, a, b);
        BinaryNode perimeter = new BinaryNode(Double::sum, abSum, c);
        MyDoubleBiFunction divide = (double x, double y) -> x / y;
        return new BinaryNode(divide, perimeter, () -> 2.0);
    }

    /**
     * Creates a node that computes the area of the triangle ABC using Heron's formula.
     *
     * @param ax A's x coordinate
     * @param ay A's y coordinate
     * @param bx B's x coordinate
     * @param by B's y coordinate
     * @param cx C's x coordinate
     * @param cy C's y coordinate
     * @return a node that computes the triangle's area
     */
    @StudentImplementationRequired("H8.6.3")
    public static Node heron(Node ax, Node ay, Node bx, Node by, Node cx, Node cy) {
        Node a = pointDistance(bx, by, cx, cy);
        Node b = pointDistance(ax, ay, cx, cy);
        Node c = pointDistance(ax, ay, bx, by);
        Node s = halfTrianglePerimeter(a, b, c);

        BinaryNode sMinusA = new BinaryNode((double x, double y) -> x - y, s, a);
        BinaryNode sMinusB = new BinaryNode((double x, double y) -> x - y, s, b);
        BinaryNode sMinusC = new BinaryNode((double x, double y) -> x - y, s, c);

        BinaryNode prod1 = new BinaryNode((double x, double y) -> x * y, s, sMinusA);
        BinaryNode prod2 = new BinaryNode((double x, double y) -> x * y, sMinusB, sMinusC);
        BinaryNode totalProd = new BinaryNode((double x, double y) -> x * y, prod1, prod2);

        return new UnaryNode(Math::sqrt, totalProd);
    }
}
