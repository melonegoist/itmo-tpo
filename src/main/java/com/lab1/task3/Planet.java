package com.lab1.task3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Планета — небесное тело с морями и местным солнцем.
 *
 * <p>Из текста: «дамогранским морям», «дамогранского солнца» → планета Дамогран,
 * на которой есть моря и своя звезда-солнце.
 */
public class Planet {

    private final String name;

    // Список морей планеты
    private final List<Sea> seas = new ArrayList<>();

    // Местная звезда (солнце планеты)
    private Star localSun;

    // Галактическая ветвь, где расположена планета
    private GalacticArm location;

    public Planet(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название планеты не может быть пустым");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Star getLocalSun() {
        return localSun;
    }

    public void setLocalSun(Star localSun) {
        this.localSun = Objects.requireNonNull(localSun, "Местная звезда не может быть null");
    }

    public GalacticArm getLocation() {
        return location;
    }

    public void setLocation(GalacticArm location) {
        this.location = location;
    }

    /**
     * Добавляет море к планете и устанавливает обратную связь.
     *
     * @param sea море, которое следует прикрепить к планете
     */
    public void addSea(Sea sea) {
        Objects.requireNonNull(sea, "Море не может быть null");
        if (!seas.contains(sea)) {
            seas.add(sea);
            sea.setPlanet(this);
        }
    }

    /** @return неизменяемый список морей */
    public List<Sea> getSeas() {
        return Collections.unmodifiableList(seas);
    }

    /** @return true, если у планеты есть хотя бы одно море */
    public boolean hasSeas() {
        return !seas.isEmpty();
    }

    @Override
    public String toString() {
        return "Planet{name='" + name + "', seas=" + seas.size() + "}";
    }
}

