package h08;

import h08.nodes.Node;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import static org.tudalgo.algoutils.student.Student.crash;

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
        // TODO H8.6.1
        return crash("H8.6.1");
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
        // TODO H8.6.2
        return crash("H8.6.2");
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
        // TODO H8.6.3
        return crash("H8.6.3");
    }
}
