package com.lab1.util;

public enum MathConstants {

    PI(3.1415926535),
    PI_HALF(PI.toValue()/2),
    EXACT_TAN_PI_4(1.0),
    PI_OVER_4(PI.toValue()/4.0),
    SQRT2(1.4142135623730951),
    SQRT3(1.7320508075688772),

    X_PI_12(PI.toValue() / 12),   // 15°
    X_PI_8(PI.toValue() / 8),    // 22.5
    X_PI_6(PI.toValue() / 6),    // 30°
    X_PI_4(PI.toValue() / 4),    // 45°

    TAN_PI_4(1.0),
    TAN_PI_6(1.0 / SQRT3.toValue()),
    TAN_PI_8(SQRT2.toValue() - 1.0),
    TAN_PI_12(2.0 - SQRT3.toValue()),

    TOLERANCE(1e-3);

    private final double value;

    MathConstants(double value) {
        this.value = value;
    }

    public double toValue() {
        return this.value;
    }
}
