package com.lab1.task3;

import java.util.Objects;

/**
 * Спиральная ветвь галактики.
 *
 * <p>Из текста: «в противоположной спиральной ветви Галактики».
 * Ветвь принадлежит галактике, имеет тип («спиральная»),
 * и признак «противоположная» — относительно некоторой точки отсчёта.
 */
public class GalacticArm {

    // Тип ветви, например "спиральная"
    private final String type;

    // Признак: является ли ветвь противоположной относительно ссылочной
    private final boolean opposite;

    // Галактика, которой принадлежит ветвь
    private Galaxy galaxy;

    public GalacticArm(String type, boolean opposite) {
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Тип ветви не может быть пустым");
        }
        this.type     = type;
        this.opposite = opposite;
    }

    public String getType() {
        return type;
    }

    public boolean isOpposite() {
        return opposite;
    }

    public Galaxy getGalaxy() {
        return galaxy;
    }

    // Устанавливает галактику-владельца и регистрирует ветвь в ней.
    public void setGalaxy(Galaxy galaxy) {
        Objects.requireNonNull(galaxy, "Галактика не может быть null");
        this.galaxy = galaxy;
        galaxy.addArm(this);
    }

    @Override
    public String toString() {
        return "GalacticArm{type='" + type + "', opposite=" + opposite + "}";
    }
}

