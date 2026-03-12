package com.lab1.task1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.lab1.util.MathConstants.EXACT_TAN_PI_4;
import static com.lab1.util.MathConstants.PI_OVER_4;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты математических свойств функции tg(x) и поведения ряда.
 *
 * <h2>Проверяемые свойства</h2>
 * <ol>
 *   <li><b>Нечётность:</b> tg(−x) = −tg(x)</li>
 *   <li><b>Первое приближение:</b> при малом x: tg(x) ≈ x</li>
 *   <li><b>Знак результата:</b> tg(x) > 0 при x ∈ (0, π/2),  tg(x) < 0 при x ∈ (−π/2, 0)</li>
 * </ol>
 */
@DisplayName("Задание 1 — Математические свойства tg(x) и сходимость ряда")
class TanSeriesPropertiesTest {

    @ParameterizedTest(name = "x = {0}")
    @ValueSource(doubles = {0.01, 0.1, 0.3, 0.5, 0.7, 0.9, 1.0, 1.2, 1.4})
    @DisplayName("Нечётность: tg(−x) = −tg(x) для всех x в области")
    void testOddFunction(double x) {
        assertEquals(TanSeries.tan(x), -TanSeries.tan(-x), 1e-15,
                "tg должна быть нечётной функцией при x=" + x);
    }

    @Test
    @DisplayName("С 7 членами tg(π/4) совпадает с 1.0 с точностью 1e-3")
    void testSevenTermsAccuracyAtPiOver4() {
        double accuracy = 1e-3;
        assertEquals(EXACT_TAN_PI_4.toValue(), TanSeries.tan(PI_OVER_4.toValue()), accuracy);
    }

    // ═══════════════════════════════════════════════════════════════
    //  3. Первое приближение при малом x: tg(x) ≈ x
    // ═══════════════════════════════════════════════════════════════

    @ParameterizedTest(name = "x = {0}")
    @ValueSource(doubles = {0.001, 0.005, 0.01, 0.02, 0.05})
    @DisplayName("При малом x первый член ряда: tg(x) ≈ x")
    void testFirstTermApproximation(double x) {
        assertEquals(x, TanSeries.tan(x), 0.0001);
    }

    @ParameterizedTest(name = "x = {0} > 0")
    @ValueSource(doubles = {0.1, 0.5, 1.0, 1.4})
    @DisplayName("tg(x) > 0 при x ∈ (0, π/2)")
    void testPositiveForPositiveX(double x) {
        assertTrue(TanSeries.tan(x) > 0,
                "tg(" + x + ") должен быть положительным");
    }

    @ParameterizedTest(name = "x = {0} < 0")
    @ValueSource(doubles = {-0.1, -0.5, -1.0, -1.4})
    @DisplayName("tg(x) < 0 при x ∈ (−π/2, 0)")
    void testNegativeForNegativeX(double x) {
        assertTrue(TanSeries.tan(x) < 0,
                "tg(" + x + ") должен быть отрицательным");
    }

    @Test
    @DisplayName("Монотонное возрастание: x1 < x2 ⇒ tg(x1) < tg(x2)")
    void testMonotonicallyIncreasing() {
        double[] xs = {-1.4, -1.0, -0.5, 0.0, 0.5, 1.0, 1.4};
        for (int i = 0; i < xs.length - 1; i++) {
            assertTrue(TanSeries.tan(xs[i]) < TanSeries.tan(xs[i + 1]),
                    "tg(%s) < tg(%s) не выполнено".formatted(xs[i], xs[i + 1]));
        }
    }
}

