package com.lab1.task3;

/**
 * Ионно-реактивный дельта-катер — транспортное средство с конечным автоматом состояний.
 *
 * <p>Из текста: «ионно-реактивном дельта-катере, сверкающем и переливающемся
 * в лучах дамогранского солнца. Незадолго до этого катер был пришвартован у
 * Дамогранского Космодока. Зафод разогнался до максимальной скорости».
 *
 * <h2>Диаграмма состояний</h2>
 * <pre>
 *            launch()              accelerate()
 *  DOCKED ──────────► NAVIGATING ──────────────► RACING
 *    ▲                    │  ▲                      │
 *    │      dock()        │  └──── decelerate() ────┘
 *    └────────────────────┘
 *
 *  NAVIGATING ──┐
 *               ├── breakdown() ──► MAINTENANCE ── repair() ──► DOCKED
 *  RACING ──────┘
 * </pre>
 */
public class DeltaCutter {

    // Тип двигателя, например "ионно-реактивный"
    private final String propulsionType;

    // Признак: сверкает ли катер
    private boolean shining;

    // Признак: переливается ли катер
    private boolean glistening;

    // Текущее состояние катера
    private VehicleState state;

    // Владелец судна
    private Person owner;

    public DeltaCutter(String propulsionType) {
        if (propulsionType == null || propulsionType.isBlank()) {
            throw new IllegalArgumentException("Тип двигателя не может быть пустым");
        }
        this.propulsionType = propulsionType;
        this.state = VehicleState.DOCKED; // начальное состояние
    }

    public String getPropulsionType() { return propulsionType; }
    public boolean isShining()        { return shining; }
    public boolean isGlistening()     { return glistening; }
    public VehicleState getState()    { return state; }
    public Person getOwner()          { return owner; }

    public void setShining(boolean shining)       { this.shining = shining; }
    public void setGlistening(boolean glistening) { this.glistening = glistening; }

    public void setOwner(Person owner) {
        this.owner = owner;
        if (owner != null && owner.getVehicle() != this) {
            owner.setVehicle(this);
        }
    }

    /**
     * @return true, если катер «красиво блестит»: одновременно сверкает и переливается.
     */
    public boolean isGleaming() {
        return shining && glistening;
    }

    /**
     * Отплыть от дока.
     * DOCKED → NAVIGATING
     *
     * @throws IllegalStateException если катер не пришвартован
     */
    public void launch() {
        requireState(VehicleState.DOCKED, "отплыть от дока");
        state = VehicleState.NAVIGATING;
    }

    /**
     * Разогнаться до максимальной скорости.
     * NAVIGATING → RACING
     *
     * @throws IllegalStateException если катер не в режиме навигации
     */
    public void accelerate() {
        requireState(VehicleState.NAVIGATING, "разогнаться");
        state = VehicleState.RACING;
    }

    /**
     * Сбросить скорость до навигационной.
     * RACING → NAVIGATING
     *
     * @throws IllegalStateException если катер не в гоночном режиме
     */
    public void decelerate() {
        requireState(VehicleState.RACING, "замедлиться");
        state = VehicleState.NAVIGATING;
    }

    /**
     * Пришвартоваться.
     * NAVIGATING → DOCKED
     *
     * @throws IllegalStateException если катер не в режиме навигации
     */
    public void dock() {
        requireState(VehicleState.NAVIGATING, "пришвартоваться");
        state = VehicleState.DOCKED;
    }

    /**
     * Поломка (во время навигации или гонки).
     * NAVIGATING | RACING → MAINTENANCE
     *
     * @throws IllegalStateException если катер не движется
     */
    public void breakdown() {
        if (state != VehicleState.NAVIGATING && state != VehicleState.RACING) {
            throw new IllegalStateException(
                    "Поломка возможна только во время движения, текущее состояние: " + state);
        }
        state = VehicleState.MAINTENANCE;
    }

    /**
     * Ремонт завершён.
     * MAINTENANCE → DOCKED
     *
     * @throws IllegalStateException если катер не на техобслуживании
     */
    public void repair() {
        requireState(VehicleState.MAINTENANCE, "завершить ремонт");
        state = VehicleState.DOCKED;
    }

    private void requireState(VehicleState required, String action) {
        if (state != required) {
            throw new IllegalStateException(
                    "Чтобы %s, катер должен быть в состоянии %s, но он в состоянии %s"
                            .formatted(action, required, state));
        }
    }

    @Override
    public String toString() {
        return "DeltaCutter{propulsion='%s', state=%s, shining=%b, glistening=%b}"
                .formatted(propulsionType, state, shining, glistening);
    }
}
