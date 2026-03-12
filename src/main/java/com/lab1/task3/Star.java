package com.lab1.task3;

/**
 * Звезда — точка отсчёта расстояний в тексте.
 *
 * <p>Из текста: «в пятистах тысяч световых лет от звезды по имени Солнце».
 * Звезда обладает именем и может служить опорной точкой для вычисления расстояний.
 */
public class Star {

    private final String name;

    public Star(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название звезды не может быть пустым");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * Возвращает расстояние от этой звезды до указанного места назначения
     * в световых годах. Простейшая модель: расстояние задаётся
     * при вычислении как параметр.
     *
     * @param distanceLightYears расстояние в световых годах
     * @return то же число (identity), но метод семантически оформляет «дистанцию от звезды»
     */
    public double distanceTo(double distanceLightYears) {
        if (distanceLightYears < 0) {
            throw new IllegalArgumentException("Расстояние не может быть отрицательным");
        }
        return distanceLightYears;
    }

    @Override
    public String toString() {
        return "Star{name='" + name + "'}";
    }
}

