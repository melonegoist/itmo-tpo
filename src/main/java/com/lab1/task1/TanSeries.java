package com.lab1.task1;

/**
 * Ряд сходится при |x| < π/2.
 */
public class TanSeries {

    public static final int TERMS = 7;

    private static final double[] NUMERATORS = {1, 1, 2, 17, 62, 1382, 21844};
    private static final double[] DENOMINATORS = {1, 3, 15, 315, 2835, 155925, 6081075};

    public static double tan(double x) {
        double PI = 3.1415926535;

        if (Math.abs(x) >= PI / 2) {
            throw new IllegalArgumentException(
                    "Аргумент x=" + x + " лежит вне области сходимости ряда (-π/2, π/2)."
            );
        }

        double result = 0.0;

        // tg(x) = x + x^3/3 + 2x^5/15 + 17x^7/315 + 62x^9/2835 + 1382x^11/155925 + ...
        // tg(x) = (1*x^0)/1 + (1*x^3)/3 + (2*x^5)/15 + (17*x^7)/315 + (62*x^9)/2835 + (1382*x^11)/155925 + ...
        // при |x| < π/2
        for (int i = 0; i < TERMS; i++) {
            int power = 2 * i + 1;
            result += (NUMERATORS[i] / DENOMINATORS[i]) * Math.pow(x, power);
        }

        return result;
    }
}

