package com.lab1.task3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тестовое покрытие доменной модели.
 *
 * <h2>Исходный текст (расширенный)</h2>
 * <blockquote>
 * «Очень далеко, в противоположной спиральной ветви Галактики, в пятистах тысяч
 * световых лет от звезды по имени Солнце, Зафод Библброкс, президент Имперского
 * Галактического Правительства, мчался по дамогранским морям в своём
 * ионно-реактивном дельта-катере, сверкающем и переливающемся в лучах дамогранского
 * солнца. Незадолго до этого дельта-катер был пришвартован у Дамогранского
 * Космодока, а сам Зафод занимался делами правительства. Дамогранское море было
 * неспокойным. Отчалив, Зафод разогнался до максимальной скорости.
 * По прибытии к месту назначения катер снова пришвартовался,
 * а Зафод отдохнул перед следующим государственным делом.»
 * </blockquote>
 *
 * <h2>UML-диаграмма классов</h2>
 * <pre>
 * ┌───────────────┐  1    1..*  ┌───────────────────┐
 * │    Galaxy     │────────────►│    GalacticArm    │
 * │ name: String  │             │ type: String      │
 * └───────────────┘             │ opposite: boolean │
 *                               └────────┬──────────┘
 *                                        │ location 0..1
 *                                        ▼
 * ┌────────────┐  localSun   ┌───────────────────────┐  1..*  ┌──────────────┐
 * │   Star     │◄────────────│        Planet         │───────►│     Sea      │
 * │ name:String│             │ name: String          │        │ name: String │
 * └────────────┘             └───────────────────────┘        │ condition:   │
 *                                                              │ SeaCondition │
 *                                                              └──────────────┘
 *
 * ┌────────────────────────────────────┐
 * │              Person                │
 * │ name: String                       │
 * │ title: String                      │
 * │ state: PersonState                 │◄──────────┐
 * └─────────────────────┬──────────────┘           │president
 *                       │ 1                        │
 *                       ▼                   ┌──────┴───────────────┐
 *              ┌────────────────┐           │     Government       │
 *              │  DeltaCutter   │           │ name: String         │
 *              │propulsion:     │           │ state: GovernmentState│
 *              │  String        │           └──────────────────────┘
 *              │ state:         │
 *              │  VehicleState  │
 *              └────────────────┘
 *
 * Перечисления состояний:
 *  VehicleState  : DOCKED | NAVIGATING | RACING | MAINTENANCE
 *  PersonState   : IDLE | TRAVELING | GOVERNING | RESTING
 *  GovernmentState: ACTIVE | IN_TRANSITION | DISSOLVED
 *  SeaCondition  : CALM | ROUGH | STORMY
 * </pre>
 *
 * <h2>Диаграмма состояний DeltaCutter</h2>
 * <pre>
 *  DOCKED ──launch()──► NAVIGATING ──accelerate()──► RACING
 *    ▲         dock() ◄──────┤  ▲     decelerate() ◄──────┤
 *    │                       │  │
 *    └──repair()── MAINTENANCE◄─┴────── breakdown() ──────┘
 * </pre>
 *
 * <h2>Диаграмма состояний Person</h2>
 * <pre>
 *  IDLE ──govern()──► GOVERNING ──stopGoverning()──► IDLE
 *    ▲  └──startTravel()──► TRAVELING ──arrive()──────┘
 *    │
 *  rest() (из любого) ──► RESTING ──wakeUp()──► IDLE
 * </pre>
 *
 * <h2>Диаграмма состояний Government</h2>
 * <pre>
 *  ACTIVE ──beginPresidentChange()──► IN_TRANSITION ──confirmNewPresident()──► ACTIVE
 *    └──dissolve()──► DISSOLVED
 * </pre>
 */
@DisplayName("Задание 3 — Доменная модель с состояниями")
class DomainModelTest {

    private Galaxy        milkyWay;
    private GalacticArm   oppositeArm;
    private Star          sun;
    private Star          damogreSun;
    private Planet        damogran;
    private Sea           damogreSea;
    private Government    imperialGov;
    private Person        zaphod;
    private DeltaCutter   deltaCutter;

    /**
     * Доменная модель в начальном состоянии (перед отплытием):
     *  - Зафод занят делами правительства (GOVERNING)
     *  - Катер пришвартован (DOCKED)
     *  - Море неспокойное (ROUGH)
     *  - Правительство активно (ACTIVE)
     */
    @BeforeEach
    void buildModel() {
        milkyWay    = new Galaxy("Млечный Путь");
        oppositeArm = new GalacticArm("спиральная", true);
        oppositeArm.setGalaxy(milkyWay);

        sun        = new Star("Солнце");
        damogreSun = new Star("Дамогранское солнце");

        damogran = new Planet("Дамогран");
        damogran.setLocalSun(damogreSun);
        damogran.setLocation(oppositeArm);

        damogreSea = new Sea("Дамогранское море");
        damogreSea.setCondition(SeaCondition.ROUGH);
        damogran.addSea(damogreSea);

        imperialGov = new Government("Имперское Галактическое Правительство");

        zaphod = new Person("Зафод Библброкс");
        zaphod.setTitle("Президент");
        imperialGov.appointPresident(zaphod);

        zaphod.govern();
        zaphod.setLocation(damogran);

        deltaCutter = new DeltaCutter("ионно-реактивный");
        deltaCutter.setShining(true);
        deltaCutter.setGlistening(true);
        deltaCutter.setOwner(zaphod);
    }

    @Nested
    @DisplayName("Galaxy — Галактика")
    class GalaxyTests {

        @Test
        @DisplayName("Название галактики корректно")
        void testName() {
            assertEquals("Млечный Путь", milkyWay.getName());
        }

        @Test
        @DisplayName("Галактика содержит добавленную ветвь")
        void testContainsArm() {
            assertTrue(milkyWay.getArms().contains(oppositeArm));
        }

        @Test
        @DisplayName("Повторное добавление ветви не создаёт дубликат")
        void testNoDuplicateArm() {
            milkyWay.addArm(oppositeArm);
            assertEquals(1, milkyWay.getArms().size());
        }

        @Test
        @DisplayName("addArm(null) → NullPointerException")
        void testAddNullArm() {
            assertThrows(NullPointerException.class, () -> milkyWay.addArm(null));
        }

        @Test
        @DisplayName("Пустое имя → IllegalArgumentException")
        void testEmptyName() {
            assertThrows(IllegalArgumentException.class, () -> new Galaxy(""));
            assertThrows(IllegalArgumentException.class, () -> new Galaxy(null));
        }
    }

    @Nested
    @DisplayName("GalacticArm — Спиральная ветвь")
    class GalacticArmTests {

        @Test
        @DisplayName("Тип ветви — спиральная")
        void testType() {
            assertEquals("спиральная", oppositeArm.getType());
        }

        @Test
        @DisplayName("Ветвь помечена как противоположная")
        void testOpposite() {
            assertTrue(oppositeArm.isOpposite());
        }

        @Test
        @DisplayName("Ветвь знает свою галактику")
        void testGalaxyRef() {
            assertEquals(milkyWay, oppositeArm.getGalaxy());
        }

        @Test
        @DisplayName("Ветвь, не являющаяся противоположной: isOpposite=false")
        void testNonOpposite() {
            assertFalse(new GalacticArm("спиральная", false).isOpposite());
        }

        @Test
        @DisplayName("setGalaxy(null) → NullPointerException")
        void testSetNullGalaxy() {
            GalacticArm arm = new GalacticArm("спиральная", false);
            assertThrows(NullPointerException.class, () -> arm.setGalaxy(null));
        }
    }

    @Nested
    @DisplayName("Star — Звезда")
    class StarTests {

        @Test
        @DisplayName("Имя звезды корректно")
        void testName() {
            assertEquals("Солнце", sun.getName());
        }

        @Test
        @DisplayName("distanceTo(500_000) = 500_000")
        void testDistance() {
            assertEquals(500_000.0, sun.distanceTo(500_000.0), 0.0);
        }

        @Test
        @DisplayName("distanceTo(0) корректно")
        void testZeroDistance() {
            assertDoesNotThrow(() -> sun.distanceTo(0));
        }

        @Test
        @DisplayName("distanceTo(−1) → IllegalArgumentException")
        void testNegativeDistance() {
            assertThrows(IllegalArgumentException.class, () -> sun.distanceTo(-1));
        }
    }

    @Nested
    @DisplayName("Sea — Море с состоянием поверхности")
    class SeaTests {

        @Test
        @DisplayName("Начальное состояние из @BeforeEach — ROUGH")
        void testInitialCondition() {
            assertEquals(SeaCondition.ROUGH, damogreSea.getCondition());
        }

        @Test
        @DisplayName("ROUGH: не тихое, не опасное")
        void testRoughNotCalmNotDangerous() {
            assertFalse(damogreSea.isCalm());
            assertFalse(damogreSea.isDangerous());
        }

        @Test
        @DisplayName("setCondition(CALM) → isCalm=true, isDangerous=false")
        void testSetCalm() {
            damogreSea.setCondition(SeaCondition.CALM);
            assertTrue(damogreSea.isCalm());
            assertFalse(damogreSea.isDangerous());
        }

        @Test
        @DisplayName("setCondition(STORMY) → isDangerous=true, isCalm=false")
        void testSetStormy() {
            damogreSea.setCondition(SeaCondition.STORMY);
            assertTrue(damogreSea.isDangerous());
            assertFalse(damogreSea.isCalm());
        }

        @Test
        @DisplayName("setCondition(null) → NullPointerException")
        void testSetNullCondition() {
            assertThrows(NullPointerException.class, () -> damogreSea.setCondition(null));
        }

        @Test
        @DisplayName("Море знает свою планету")
        void testPlanet() {
            assertEquals(damogran, damogreSea.getPlanet());
        }

        @ParameterizedTest(name = "condition = {0}")
        @EnumSource(SeaCondition.class)
        @DisplayName("Все значения SeaCondition устанавливаются без ошибок")
        void testAllConditions(SeaCondition condition) {
            assertDoesNotThrow(() -> damogreSea.setCondition(condition));
            assertEquals(condition, damogreSea.getCondition());
        }
    }

    @Nested
    @DisplayName("Planet — Дамогран")
    class PlanetTests {

        @Test
        @DisplayName("Название планеты корректно")
        void testName() {
            assertEquals("Дамогран", damogran.getName());
        }

        @Test
        @DisplayName("Местное солнце установлено")
        void testLocalSun() {
            assertEquals(damogreSun, damogran.getLocalSun());
        }

        @Test
        @DisplayName("Планета в противоположной ветви")
        void testLocation() {
            assertTrue(damogran.getLocation().isOpposite());
        }

        @Test
        @DisplayName("Планета имеет море")
        void testHasSeas() {
            assertTrue(damogran.hasSeas());
            assertEquals(1, damogran.getSeas().size());
        }

        @Test
        @DisplayName("addSea устанавливает двустороннюю связь")
        void testAddSeaBidirectional() {
            Sea newSea = new Sea("Второе море");
            damogran.addSea(newSea);
            assertEquals(damogran, newSea.getPlanet());
            assertEquals(2, damogran.getSeas().size());
        }

        @Test
        @DisplayName("addSea(null) → NullPointerException")
        void testAddNullSea() {
            assertThrows(NullPointerException.class, () -> damogran.addSea(null));
        }

        @Test
        @DisplayName("setLocalSun(null) → NullPointerException")
        void testSetNullSun() {
            assertThrows(NullPointerException.class, () -> damogran.setLocalSun(null));
        }

        @Test
        @DisplayName("Повторное добавление моря — нет дубликата")
        void testNoDuplicateSea() {
            damogran.addSea(damogreSea);
            assertEquals(1, damogran.getSeas().size());
        }
    }

    @Nested
    @DisplayName("Government — Правительство и автомат состояний")
    class GovernmentTests {

        @Test
        @DisplayName("Начальное состояние после @BeforeEach — ACTIVE")
        void testInitialState() {
            assertEquals(GovernmentState.ACTIVE, imperialGov.getState());
        }

        @Test
        @DisplayName("Правительство знает своего президента")
        void testPresident() {
            assertTrue(imperialGov.hasPresident());
            assertEquals(zaphod, imperialGov.getPresident());
        }

        @Test
        @DisplayName("beginPresidentChange: ACTIVE → IN_TRANSITION")
        void testBeginPresidentChange() {
            imperialGov.beginPresidentChange();
            assertEquals(GovernmentState.IN_TRANSITION, imperialGov.getState());
        }

        @Test
        @DisplayName("confirmNewPresident: IN_TRANSITION → ACTIVE")
        void testConfirmNewPresident() {
            Person newPres = new Person("Марвин");
            imperialGov.beginPresidentChange();
            imperialGov.confirmNewPresident(newPres);

            assertEquals(GovernmentState.ACTIVE, imperialGov.getState());
            assertEquals(newPres, imperialGov.getPresident());
        }

        @Test
        @DisplayName("confirmNewPresident устанавливает двустороннюю связь")
        void testConfirmPresidentBidirectional() {
            Person newPres = new Person("Марвин");
            imperialGov.beginPresidentChange();
            imperialGov.confirmNewPresident(newPres);
            assertEquals(imperialGov, newPres.getGovernment());
        }

        @Test
        @DisplayName("appointPresident: удобный метод (ACTIVE → IN_TRANSITION → ACTIVE)")
        void testAppointPresident() {
            Person ford = new Person("Форд Префект");
            imperialGov.appointPresident(ford);
            assertEquals(GovernmentState.ACTIVE, imperialGov.getState());
            assertEquals(ford, imperialGov.getPresident());
        }

        @Test
        @DisplayName("dissolve: ACTIVE → DISSOLVED")
        void testDissolve() {
            imperialGov.dissolve();
            assertEquals(GovernmentState.DISSOLVED, imperialGov.getState());
        }

        @Test
        @DisplayName("dissolve из IN_TRANSITION → DISSOLVED")
        void testDissolveFromInTransition() {
            imperialGov.beginPresidentChange();
            imperialGov.dissolve();
            assertEquals(GovernmentState.DISSOLVED, imperialGov.getState());
        }

        @Test
        @DisplayName("beginPresidentChange дважды → IllegalStateException")
        void testDoubleBeginThrows() {
            imperialGov.beginPresidentChange();
            assertThrows(IllegalStateException.class,
                    () -> imperialGov.beginPresidentChange());
        }

        @Test
        @DisplayName("confirmNewPresident без beginPresidentChange → IllegalStateException")
        void testConfirmWithoutBeginThrows() {
            Person p = new Person("Кто-то");
            assertThrows(IllegalStateException.class,
                    () -> imperialGov.confirmNewPresident(p));
        }

        @Test
        @DisplayName("beginPresidentChange после dissolve → IllegalStateException")
        void testBeginAfterDissolveThrows() {
            imperialGov.dissolve();
            assertThrows(IllegalStateException.class,
                    () -> imperialGov.beginPresidentChange());
        }

        @Test
        @DisplayName("dissolve дважды → IllegalStateException")
        void testDoubleDissolveThrows() {
            imperialGov.dissolve();
            assertThrows(IllegalStateException.class,
                    () -> imperialGov.dissolve());
        }

        @Test
        @DisplayName("appointPresident(null) → NullPointerException")
        void testAppointNullThrows() {
            assertThrows(NullPointerException.class,
                    () -> imperialGov.appointPresident(null));
        }

        @Test
        @DisplayName("confirmNewPresident(null) → NullPointerException")
        void testConfirmNullThrows() {
            imperialGov.beginPresidentChange();
            assertThrows(NullPointerException.class,
                    () -> imperialGov.confirmNewPresident(null));
        }
    }

    @Nested
    @DisplayName("Person — Зафод и автомат состояний")
    class PersonTests {

        @Test
        @DisplayName("Начальное состояние после @BeforeEach — GOVERNING")
        void testInitialState() {
            assertEquals(PersonState.GOVERNING, zaphod.getState());
        }

        @Test
        @DisplayName("Имя и должность корректны")
        void testNameAndTitle() {
            assertEquals("Зафод Библброкс", zaphod.getName());
            assertEquals("Президент", zaphod.getTitle());
        }

        @Test
        @DisplayName("isPresident() = true (установлен через appointPresident)")
        void testIsPresident() {
            assertTrue(zaphod.isPresident());
        }

        @Test
        @DisplayName("stopGoverning: GOVERNING → IDLE")
        void testStopGoverning() {
            zaphod.stopGoverning();
            assertEquals(PersonState.IDLE, zaphod.getState());
        }

        @Test
        @DisplayName("startTravel из GOVERNING → TRAVELING")
        void testStartTravelFromGoverning() {
            zaphod.startTravel();
            assertEquals(PersonState.TRAVELING, zaphod.getState());
        }

        @Test
        @DisplayName("startTravel из IDLE → TRAVELING")
        void testStartTravelFromIdle() {
            zaphod.stopGoverning();
            zaphod.startTravel();
            assertEquals(PersonState.TRAVELING, zaphod.getState());
        }

        @Test
        @DisplayName("arrive: TRAVELING → IDLE")
        void testArrive() {
            zaphod.startTravel();
            zaphod.arrive();
            assertEquals(PersonState.IDLE, zaphod.getState());
        }

        @Test
        @DisplayName("govern: IDLE → GOVERNING")
        void testGovern() {
            zaphod.stopGoverning();
            zaphod.govern();
            assertEquals(PersonState.GOVERNING, zaphod.getState());
        }

        @Test
        @DisplayName("rest из GOVERNING → RESTING")
        void testRestFromGoverning() {
            zaphod.rest();
            assertEquals(PersonState.RESTING, zaphod.getState());
        }

        @Test
        @DisplayName("rest из TRAVELING → RESTING")
        void testRestFromTraveling() {
            zaphod.startTravel();
            zaphod.rest();
            assertEquals(PersonState.RESTING, zaphod.getState());
        }

        @Test
        @DisplayName("wakeUp: RESTING → IDLE")
        void testWakeUp() {
            zaphod.rest();
            zaphod.wakeUp();
            assertEquals(PersonState.IDLE, zaphod.getState());
        }

        @Test
        @DisplayName("govern из TRAVELING → IllegalStateException")
        void testGovernFromTravelingThrows() {
            zaphod.startTravel();
            assertThrows(IllegalStateException.class, () -> zaphod.govern());
        }

        @Test
        @DisplayName("stopGoverning из IDLE → IllegalStateException")
        void testStopGoverningFromIdleThrows() {
            zaphod.stopGoverning();   // GOVERNING → IDLE
            assertThrows(IllegalStateException.class, () -> zaphod.stopGoverning());
        }

        @Test
        @DisplayName("arrive из IDLE → IllegalStateException")
        void testArriveFromIdleThrows() {
            zaphod.stopGoverning();
            assertThrows(IllegalStateException.class, () -> zaphod.arrive());
        }

        @Test
        @DisplayName("startTravel из TRAVELING → IllegalStateException")
        void testStartTravelFromTravelingThrows() {
            zaphod.startTravel();
            assertThrows(IllegalStateException.class, () -> zaphod.startTravel());
        }

        @Test
        @DisplayName("startTravel из RESTING → IllegalStateException")
        void testStartTravelFromRestingThrows() {
            zaphod.rest();
            assertThrows(IllegalStateException.class, () -> zaphod.startTravel());
        }

        @Test
        @DisplayName("wakeUp из IDLE → IllegalStateException")
        void testWakeUpFromIdleThrows() {
            zaphod.stopGoverning();
            assertThrows(IllegalStateException.class, () -> zaphod.wakeUp());
        }

        @Test
        @DisplayName("Персонаж без правительства: isPresident=false")
        void testNotPresident() {
            assertFalse(new Person("Никто").isPresident());
        }

        @Test
        @DisplayName("Пустое имя → IllegalArgumentException")
        void testEmptyNameThrows() {
            assertThrows(IllegalArgumentException.class, () -> new Person(""));
            assertThrows(IllegalArgumentException.class, () -> new Person(null));
        }
    }

    @Nested
    @DisplayName("DeltaCutter — Катер и автомат состояний")
    class DeltaCutterTests {

        @Test
        @DisplayName("Начальное состояние — DOCKED")
        void testInitialState() {
            assertEquals(VehicleState.DOCKED, deltaCutter.getState());
        }

        @Test
        @DisplayName("Тип двигателя — ионно-реактивный")
        void testPropulsion() {
            assertEquals("ионно-реактивный", deltaCutter.getPropulsionType());
        }

        @Test
        @DisplayName("shining=true, glistening=true, isGleaming=true")
        void testGleaming() {
            assertTrue(deltaCutter.isShining());
            assertTrue(deltaCutter.isGlistening());
            assertTrue(deltaCutter.isGleaming());
        }

        @Test
        @DisplayName("isGleaming=false если только shining")
        void testNotGleamingIfOnlyShining() {
            DeltaCutter c = new DeltaCutter("турбинный");
            c.setShining(true);
            assertFalse(c.isGleaming());
        }

        @Test
        @DisplayName("isGleaming=false если ни один флаг не установлен")
        void testNotGleamingDefault() {
            assertFalse(new DeltaCutter("паровой").isGleaming());
        }

        @Test
        @DisplayName("launch: DOCKED → NAVIGATING")
        void testLaunch() {
            deltaCutter.launch();
            assertEquals(VehicleState.NAVIGATING, deltaCutter.getState());
        }

        @Test
        @DisplayName("accelerate: NAVIGATING → RACING")
        void testAccelerate() {
            deltaCutter.launch();
            deltaCutter.accelerate();
            assertEquals(VehicleState.RACING, deltaCutter.getState());
        }

        @Test
        @DisplayName("decelerate: RACING → NAVIGATING")
        void testDecelerate() {
            deltaCutter.launch();
            deltaCutter.accelerate();
            deltaCutter.decelerate();
            assertEquals(VehicleState.NAVIGATING, deltaCutter.getState());
        }

        @Test
        @DisplayName("dock: NAVIGATING → DOCKED")
        void testDock() {
            deltaCutter.launch();
            deltaCutter.dock();
            assertEquals(VehicleState.DOCKED, deltaCutter.getState());
        }

        @Test
        @DisplayName("breakdown из NAVIGATING → MAINTENANCE")
        void testBreakdownFromNavigating() {
            deltaCutter.launch();
            deltaCutter.breakdown();
            assertEquals(VehicleState.MAINTENANCE, deltaCutter.getState());
        }

        @Test
        @DisplayName("breakdown из RACING → MAINTENANCE")
        void testBreakdownFromRacing() {
            deltaCutter.launch();
            deltaCutter.accelerate();
            deltaCutter.breakdown();
            assertEquals(VehicleState.MAINTENANCE, deltaCutter.getState());
        }

        @Test
        @DisplayName("repair: MAINTENANCE → DOCKED")
        void testRepair() {
            deltaCutter.launch();
            deltaCutter.breakdown();
            deltaCutter.repair();
            assertEquals(VehicleState.DOCKED, deltaCutter.getState());
        }

        @Test
        @DisplayName("launch дважды → IllegalStateException")
        void testLaunchTwiceThrows() {
            deltaCutter.launch();
            assertThrows(IllegalStateException.class, () -> deltaCutter.launch());
        }

        @Test
        @DisplayName("accelerate из DOCKED → IllegalStateException")
        void testAccelerateFromDockedThrows() {
            assertThrows(IllegalStateException.class, () -> deltaCutter.accelerate());
        }

        @Test
        @DisplayName("decelerate из NAVIGATING → IllegalStateException")
        void testDecelerateFromNavigatingThrows() {
            deltaCutter.launch();
            assertThrows(IllegalStateException.class, () -> deltaCutter.decelerate());
        }

        @Test
        @DisplayName("dock из DOCKED → IllegalStateException")
        void testDockFromDockedThrows() {
            assertThrows(IllegalStateException.class, () -> deltaCutter.dock());
        }

        @Test
        @DisplayName("breakdown из DOCKED → IllegalStateException")
        void testBreakdownFromDockedThrows() {
            assertThrows(IllegalStateException.class, () -> deltaCutter.breakdown());
        }

        @Test
        @DisplayName("repair из NAVIGATING → IllegalStateException")
        void testRepairFromNavigatingThrows() {
            deltaCutter.launch();
            assertThrows(IllegalStateException.class, () -> deltaCutter.repair());
        }

        @Test
        @DisplayName("Владелец катера — Зафод, двусторонняя связь")
        void testOwnerBidirectional() {
            assertEquals(zaphod, deltaCutter.getOwner());
            assertEquals(deltaCutter, zaphod.getVehicle());
        }

        @Test
        @DisplayName("Пустой тип двигателя → IllegalArgumentException")
        void testEmptyPropulsionThrows() {
            assertThrows(IllegalArgumentException.class, () -> new DeltaCutter(""));
            assertThrows(IllegalArgumentException.class, () -> new DeltaCutter(null));
        }

        @ParameterizedTest(name = "state = {0}")
        @EnumSource(VehicleState.class)
        @DisplayName("Все значения VehicleState перечислены (полнота enum)")
        void testAllVehicleStatesExist(VehicleState state) {
            assertNotNull(state);
        }
    }

    @Nested
    @DisplayName("Интеграция — полный сценарий «Зафод мчится по морям»")
    class IntegrationTests {

        @Test
        @DisplayName("Сценарий: Зафод отчалил и разогнался")
        void testZaphodDeparture() {
            // начало: GOVERNING / DOCKED
            assertEquals(PersonState.GOVERNING, zaphod.getState());
            assertEquals(VehicleState.DOCKED, deltaCutter.getState());

            // Зафод садится на катер
            zaphod.startTravel();               // GOVERNING → TRAVELING
            deltaCutter.launch();               // DOCKED → NAVIGATING
            deltaCutter.accelerate();           // NAVIGATING → RACING

            assertEquals(PersonState.TRAVELING, zaphod.getState());
            assertEquals(VehicleState.RACING,   deltaCutter.getState());
        }

        @Test
        @DisplayName("Сценарий: прибытие и отдых")
        void testZaphodArrival() {
            zaphod.startTravel();
            deltaCutter.launch();
            deltaCutter.accelerate();
            deltaCutter.decelerate();           // RACING → NAVIGATING
            deltaCutter.dock();                 // NAVIGATING → DOCKED

            zaphod.arrive();                    // TRAVELING → IDLE
            zaphod.rest();                      // IDLE → RESTING

            assertEquals(VehicleState.DOCKED,   deltaCutter.getState());
            assertEquals(PersonState.RESTING,   zaphod.getState());
        }

        @Test
        @DisplayName("Сценарий: возобновление государственных дел после отдыха")
        void testZaphodResumeGoverning() {
            zaphod.rest();                      // GOVERNING → RESTING
            zaphod.wakeUp();                    // RESTING → IDLE
            zaphod.govern();                    // IDLE → GOVERNING

            assertEquals(PersonState.GOVERNING, zaphod.getState());
        }

        @Test
        @DisplayName("Навигация: Зафод → Правительство → название")
        void testNavigateToGovernmentName() {
            assertEquals("Имперское Галактическое Правительство",
                    zaphod.getGovernment().getName());
        }

        @Test
        @DisplayName("Навигация: Зафод → Планета → Ветвь → Галактика")
        void testNavigateToGalaxy() {
            assertEquals("Млечный Путь",
                    zaphod.getLocation().getLocation().getGalaxy().getName());
        }

        @Test
        @DisplayName("Расстояние от Солнца до Дамограна — 500 000 св. лет")
        void testDistance() {
            assertEquals(500_000.0, sun.distanceTo(500_000.0), 0.0);
        }

        @Test
        @DisplayName("Море в противоположной ветви Галактики")
        void testSeaInOppositeArm() {
            assertTrue(damogran.getSeas().get(0).getPlanet()
                    .getLocation().isOpposite());
        }

        @Test
        @DisplayName("Смена правительства: beginPresidentChange + confirmNewPresident")
        void testGovernmentTransitionFlow() {
            Person ford = new Person("Форд Префект");

            imperialGov.beginPresidentChange();
            assertEquals(GovernmentState.IN_TRANSITION, imperialGov.getState());

            imperialGov.confirmNewPresident(ford);
            assertEquals(GovernmentState.ACTIVE, imperialGov.getState());
            assertEquals(ford, imperialGov.getPresident());
        }
    }
}
