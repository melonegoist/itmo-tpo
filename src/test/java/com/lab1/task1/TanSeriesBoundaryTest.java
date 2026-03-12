package com.lab1.task1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.lab1.util.MathConstants.PI_HALF;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты граничных значений и исключений для tg(x).
 *
 * <h2>Классы эквивалентности аргумента x</h2>
 * <pre>
 *  Класс            │  Диапазон           │ Ожидаемое поведение
 * ──────────────────┼─────────────────────┼─────────────────────────
 *  Допустимый       │  |x| < π/2          │ Возврат результата
 *  Граница          │  |x| = π/2          │ IllegalArgumentException
 *  Вне области      │  |x| > π/2          │ IllegalArgumentException
 * </pre>
 */
@DisplayName("Задание 1 — Граничные значения и исключения tg(x)")
class TanSeriesBoundaryTest {

    @Test
    @DisplayName("x = π/2: граница области — IllegalArgumentException")
    void testExceptionAtPiHalf() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> TanSeries.tan(PI_HALF.toValue())
        );
        assertNotNull(ex.getMessage());
    }

    @Test
    @DisplayName("x = −π/2: левая граница области — IllegalArgumentException")
    void testExceptionAtNegativePiHalf() {
        assertThrows(IllegalArgumentException.class,
                () -> TanSeries.tan(-PI_HALF.toValue()));
    }

    @ParameterizedTest(name = "x = {0} > π/2")
    @ValueSource(doubles = {1.6, 2.0, 3.14, 100.0})
    @DisplayName("x > π/2: вне области — IllegalArgumentException")
    void testExceptionBeyondBoundary(double x) {
        assertThrows(IllegalArgumentException.class,
                () -> TanSeries.tan(x));
    }

    @ParameterizedTest(name = "x = {0} < −π/2")
    @ValueSource(doubles = {-1.6, -2.0, -3.14, -100.0})
    @DisplayName("x < −π/2: вне области — IllegalArgumentException")
    void testExceptionBelowNegativeBoundary(double x) {
        assertThrows(IllegalArgumentException.class,
                () -> TanSeries.tan(x));
    }

    @Test
    @DisplayName("x = π/2 − ε: чуть меньше границы — результат конечный")
    void testJustInsideBoundary() {
        double x = PI_HALF.toValue() - 0.001;
        assertDoesNotThrow(() -> TanSeries.tan(x));
        assertTrue(Double.isFinite(TanSeries.tan(x)));
    }

    @Test
    @DisplayName("x = −π/2 + ε: чуть больше левой границы — результат конечный")
    void testJustInsideNegativeBoundary() {
        double x = -PI_HALF.toValue() + 0.001;
        assertDoesNotThrow(() -> TanSeries.tan(x));
        assertTrue(Double.isFinite(TanSeries.tan(x)));
    }
}

