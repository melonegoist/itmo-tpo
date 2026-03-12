package com.lab1.task3;

import java.util.Objects;

/**
 * Море — водный объект на поверхности планеты с изменяемым состоянием поверхности.
 *
 * <p>Из текста: «мчался по дамогранским морям»,
 * «Дамогранское море было неспокойным».
 */
public class Sea {

    private final String name;
    private SeaCondition condition;
    private Planet planet;

    public Sea(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название моря не может быть пустым");
        }
        this.name      = name;
        this.condition = SeaCondition.CALM; // начальное состояние
    }

    public String       getName()      { return name; }
    public SeaCondition getCondition() { return condition; }
    public Planet       getPlanet()    { return planet; }


    /**
     * Установить текущее состояние моря.
     *
     * @param condition новое состояние (не null)
     */
    public void setCondition(SeaCondition condition) {
        this.condition = Objects.requireNonNull(condition, "Состояние моря не может быть null");
    }

    void setPlanet(Planet planet) {
        this.planet = Objects.requireNonNull(planet);
    }


    /** @return true, если море опасно для навигации (STORMY) */
    public boolean isDangerous() {
        return condition == SeaCondition.STORMY;
    }

    /** @return true, если море спокойное (CALM) */
    public boolean isCalm() {
        return condition == SeaCondition.CALM;
    }

    @Override
    public String toString() {
        return "Sea{name='%s', condition=%s}".formatted(name, condition);
    }
}
