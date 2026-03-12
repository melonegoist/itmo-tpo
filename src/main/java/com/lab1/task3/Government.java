package com.lab1.task3;

import java.util.Objects;

/**
 * Правительство — политическая организация с конечным автоматом состояний.
 *
 * <p>Из текста: «Имперское Галактическое Правительство».
 *
 * <h2>Диаграмма состояний</h2>
 * <pre>
 *              beginPresidentChange()          confirmNewPresident()
 *  ACTIVE ─────────────────────────► IN_TRANSITION ────────────────► ACTIVE
 *    │
 *    └── dissolve() ──► DISSOLVED   (терминальное состояние)
 * </pre>
 */
public class Government {

    private final String name;
    private GovernmentState state;
    private Person president;

    public Government(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название правительства не может быть пустым");
        }
        this.name  = name;
        this.state = GovernmentState.ACTIVE;
    }

    public String          getName()      { return name; }
    public GovernmentState getState()     { return state; }
    public Person          getPresident() { return president; }


    /** @return true, если правительство имеет президента */
    public boolean hasPresident() { return president != null; }

    /**
     * назначить президента за один шаг (ACTIVE → IN_TRANSITION → ACTIVE).
     *
     * @throws IllegalStateException если правительство распущено
     * @throws NullPointerException  если person == null
     */
    public void appointPresident(Person person) {
        Objects.requireNonNull(person, "Президент не может быть null");
        beginPresidentChange();
        confirmNewPresident(person);
    }

    /**
     * Начать процедуру смены президента.
     * ACTIVE → IN_TRANSITION
     *
     * @throws IllegalStateException если правительство не в состоянии ACTIVE
     */
    public void beginPresidentChange() {
        if (state == GovernmentState.DISSOLVED) {
            throw new IllegalStateException("Правительство распущено — смена президента невозможна");
        }
        if (state == GovernmentState.IN_TRANSITION) {
            throw new IllegalStateException("Смена президента уже идёт");
        }
        state = GovernmentState.IN_TRANSITION;
    }

    /**
     * Утвердить нового президента.
     * IN_TRANSITION → ACTIVE
     *
     * @throws IllegalStateException если правительство не в состоянии IN_TRANSITION
     * @throws NullPointerException  если person == null
     */
    public void confirmNewPresident(Person person) {
        Objects.requireNonNull(person, "Президент не может быть null");
        if (state != GovernmentState.IN_TRANSITION) {
            throw new IllegalStateException(
                    "Утверждение президента возможно только в состоянии IN_TRANSITION");
        }
        this.president = person;
        state = GovernmentState.ACTIVE;
        if (person.getGovernment() != this) {
            person.setGovernment(this);
        }
    }

    /**
     * Распустить правительство.
     * ACTIVE | IN_TRANSITION → DISSOLVED
     *
     * @throws IllegalStateException если правительство уже распущено
     */
    public void dissolve() {
        if (state == GovernmentState.DISSOLVED) {
            throw new IllegalStateException("Правительство уже распущено");
        }
        state = GovernmentState.DISSOLVED;
    }

    @Override
    public String toString() {
        return "Government{name='%s', state=%s, president=%s}"
                .formatted(name, state, president != null ? president.getName() : "none");
    }
}
