package com.lab1.task3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Галактика — содержит набор спиральных ветвей.
 *
 * <p>Из текста: «в противоположной спиральной ветви Галактики».
 */
public class Galaxy {

    private final String name;
    private final List<GalacticArm> arms = new ArrayList<>();

    public Galaxy(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название галактики не может быть пустым");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Добавляет ветвь к галактике и устанавливает обратную связь.
    public void addArm(GalacticArm arm) {
        Objects.requireNonNull(arm, "Ветвь не может быть null");
        if (!arms.contains(arm)) {
            arms.add(arm);
        }
    }

    /** @return неизменяемый список ветвей галактики */
    public List<GalacticArm> getArms() {
        return Collections.unmodifiableList(arms);
    }

    @Override
    public String toString() {
        return "Galaxy{name='" + name + "', arms=" + arms.size() + "}";
    }
}

