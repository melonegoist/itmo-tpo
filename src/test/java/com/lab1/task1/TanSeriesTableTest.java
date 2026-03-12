package com.lab1.task1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static com.lab1.util.MathConstants.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <h2>Источники табличных значений</h2>
 * <pre>
 *  x        │ точное значение  │ числовой эквивалент
 * ──────────┼──────────────────┼────────────────────
 *  0        │ 0                │ 0.0
 *  π/12     │ 2 − √3           │ 0.2679491924311227
 *  π/8      │ √2 − 1           │ 0.4142135623730951
 *  π/6      │ 1/√3             │ 0.5773502691896257
 *  π/4      │ 1                │ 1.0
 *  −π/4     │ −1               │ −1.0
 *  −π/6     │ −1/√3            │ −0.5773502691896257
 *  −π/8     │ −(√2−1)          │ −0.4142135623730951
 *  −π/12    │ −(2−√3)          │ −0.2679491924311227
 * </pre>
 *
 * <h2>Вывод формул</h2>
 * <ul>
 *   <li>tg(π/4) = 1                    — по определению</li>
 *   <li>tg(π/6) = sin/cos = (1/2)/(√3/2) = 1/√3</li>
 *   <li>tg(π/8) = tg(π/4 / 2) = (1−cos(π/4))/sin(π/4) = (1−√2/2)/(√2/2) = √2−1</li>
 *   <li>tg(π/12) = tg(π/4−π/6) = (1−1/√3)/(1+1/√3) = (√3−1)/(√3+1) = 2−√3</li>
 * </ul>
 */
@DisplayName("Задание 1 — Таблица значений tg(x) (эталоны из математических таблиц)")
class TanSeriesTableTest {

    static Stream<Arguments> tanTableSource() {
        return Stream.of(
                //  x             ожидаемое tg(x)     описание
                Arguments.of(  0.0,        0.0,          "tg(0) = 0"          ),
                Arguments.of(  X_PI_12.toValue(),    TAN_PI_12.toValue(),    "tg(π/12) = 2−√3"    ),
                Arguments.of(  X_PI_8.toValue(),     TAN_PI_8.toValue(),     "tg(π/8)  = √2−1"    ),
                Arguments.of(  X_PI_6.toValue(),     TAN_PI_6.toValue(),     "tg(π/6)  = 1/√3"    ),
                Arguments.of(  X_PI_4.toValue(),     TAN_PI_4.toValue(),     "tg(π/4)  = 1"       ),
                Arguments.of( -X_PI_4.toValue(),    -TAN_PI_4.toValue(),     "tg(−π/4) = −1"      ),
                Arguments.of( -X_PI_6.toValue(),    -TAN_PI_6.toValue(),     "tg(−π/6) = −1/√3"   ),
                Arguments.of( -X_PI_8.toValue(),    -TAN_PI_8.toValue(),     "tg(−π/8) = −(√2−1)" ),
                Arguments.of( -X_PI_12.toValue(),   -TAN_PI_12.toValue(),    "tg(−π/12)= −(2−√3)" )
        );
    }

    @ParameterizedTest(name = "{2}")
    @MethodSource("tanTableSource")
    @DisplayName("tg(x) ≈ табличное значение (7 членов ряда)")
    void testTanMatchesTable(double x, double expected, String description) {
        double result = TanSeries.tan(x);
        assertEquals(expected, result, TOLERANCE.toValue(),
                "Ряд с 7 членами должен давать точность " + TOLERANCE.toValue() + " для " + description);
    }
}

