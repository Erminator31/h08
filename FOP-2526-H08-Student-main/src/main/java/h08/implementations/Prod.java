package h08.implementations;

import h08.functions.MyDoubleArrayFunction;

public class Prod implements MyDoubleArrayFunction {
    @Override
    public double apply(double[] values) {
        double result = 1.0;
        for (double value : values) {
            result *= value;
        }
        return result;
    }
}
