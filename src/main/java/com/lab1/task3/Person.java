package com.lab1.task3;

import java.util.Objects;

/**
 * Персонаж — физическое лицо с конечным автоматом состояний.
 *
 * <p>Из текста: «Зафод Библброкс, президент Имперского Галактического Правительства,
 * мчался по дамогранским морям ... Незадолго до этого Зафод занимался управлением
 * правительством. По прибытии он отдохнул перед следующим государственным делом».
 *
 * <h2>Диаграмма состояний</h2>
 * <pre>
 *              govern()              stopGoverning()
 *  IDLE ──────────────► GOVERNING ──────────────────► IDLE
 *   │  ▲                                               ▲
 *   │  │ arrive()             startTravel()            │
 *   │  └────────── TRAVELING ◄────────────────────────┘
 *   │
 *   │   rest() (из любого состояния)
 *   └──────────────► RESTING ──── wakeUp() ──────────► IDLE
 * </pre>
 */
public class Person {

    private final String name;
    private String title;
    private PersonState state;
    private Government government;
    private DeltaCutter vehicle;
    private Planet location;

    public Person(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя персонажа не может быть пустым");
        }
        this.name  = name;
        this.state = PersonState.IDLE;
    }

    public String      getName()       { return name; }
    public String      getTitle()      { return title; }
    public PersonState getState()      { return state; }
    public Government  getGovernment() { return government; }
    public DeltaCutter getVehicle()    { return vehicle; }
    public Planet      getLocation()   { return location; }

    public void setTitle(String title)     { this.title = title; }
    public void setLocation(Planet loc)    { this.location = loc; }

    void setGovernment(Government government) { this.government = government; }
    void setVehicle(DeltaCutter vehicle)      { this.vehicle = vehicle; }

    /**
     * @return true, если персонаж является действующим президентом своего правительства.
     */
    public boolean isPresident() {
        return government != null && Objects.equals(government.getPresident(), this);
    }


    /**
     * Приступить к исполнению президентских обязанностей.
     * IDLE → GOVERNING
     *
     * @throws IllegalStateException если персонаж не в состоянии IDLE
     */
    public void govern() {
        requireState(PersonState.IDLE, "приступить к управлению");
        state = PersonState.GOVERNING;
    }

    /**
     * Завершить исполнение президентских обязанностей.
     * GOVERNING → IDLE
     *
     * @throws IllegalStateException если персонаж не в состоянии GOVERNING
     */
    public void stopGoverning() {
        requireState(PersonState.GOVERNING, "завершить управление");
        state = PersonState.IDLE;
    }

    /**
     * Начать путешествие (сесть на катер).
     * IDLE | GOVERNING → TRAVELING
     *
     * @throws IllegalStateException если персонаж уже путешествует или отдыхает
     */
    public void startTravel() {
        if (state != PersonState.IDLE && state != PersonState.GOVERNING) {
            throw new IllegalStateException(
                    "Нельзя начать путешествие из состояния " + state);
        }
        state = PersonState.TRAVELING;
    }

    /**
     * Прибыть к месту назначения.
     * TRAVELING → IDLE
     *
     * @throws IllegalStateException если персонаж не путешествует
     */
    public void arrive() {
        requireState(PersonState.TRAVELING, "прибыть");
        state = PersonState.IDLE;
    }

    /**
     * Отдохнуть (можно из любого состояния).
     * any → RESTING
     */
    public void rest() {
        state = PersonState.RESTING;
    }

    /**
     * Проснуться после отдыха.
     * RESTING → IDLE
     *
     * @throws IllegalStateException если персонаж не отдыхает
     */
    public void wakeUp() {
        requireState(PersonState.RESTING, "проснуться");
        state = PersonState.IDLE;
    }

    private void requireState(PersonState required, String action) {
        if (state != required) {
            throw new IllegalStateException(
                    "Чтобы %s, персонаж должен быть в состоянии %s, но он в состоянии %s"
                            .formatted(action, required, state));
        }
    }

    @Override
    public String toString() {
        return "Person{name='%s', title='%s', state=%s}".formatted(name, title, state);
    }
}
