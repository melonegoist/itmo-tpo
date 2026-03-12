package com.lab1.task2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.lab1.task2.CheckPoint.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульное тестирование АВЛ-дерева с анализом характерных точек.
 *
 * <p>Для каждого тестового сценария:
 * <ol>
 *   <li>Задаётся последовательность вставок (исходные данные).</li>
 *   <li>Записывается эталонная последовательность характерных точек.</li>
 *   <li>Сравнивается реальный журнал с эталонным.</li>
 *   <li>Проверяются инвариант АВЛ-дерева и структурные свойства.</li>
 * </ol>
 *
 * <h2>Таблица сценариев</h2>
 * <pre>
 * ┌──────┬─────────────────────────────────────────────────────────────────────────────────────────────────────┐
 * │  №   │  Описание                                                                                           │
 * ├──────┼─────────────────────────────────────────────────────────────────────────────────────────────────────┤
 * │  T1  │  Вставка в пустое дерево → CP1, CP2, CP6, CP7                                                       │
 * │  T2  │  Вставка меньшего ключа → CP1, CP3, CP2, CP6, CP7, CP6, CP7                                        │
 * │  T3  │  Вставка большего ключа → CP1, CP4, CP2, CP6, CP7, CP6, CP7                                        │
 * │  T4  │  RR-случай (10→20→30)  → ...CP11, CP12 (RR_ROTATION)                                               │
 * │  T5  │  LL-случай (30→20→10)  → ...CP8,  CP9  (LL_ROTATION)                                               │
 * │  T6  │  LR-случай (30→10→20)  → ...CP8,  CP10 (LR_ROTATION)                                               │
 * │  T7  │  RL-случай (10→30→20)  → ...CP11, CP13 (RL_ROTATION)                                               │
 * │  T8  │  Дубликат              → CP1, CP5                                                                   │
 * └──────┴─────────────────────────────────────────────────────────────────────────────────────────────────────┘
 * </pre>
 */
@DisplayName("Задание 2 — Модульное тестирование АВЛ-дерева")
class AVLTreeTest {

    private AVLTree tree;

    @BeforeEach
    void setUp() {
        tree = new AVLTree();
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T1: Вставка в пустое дерево
    //
    //  Вставка: [10]
    //
    //  Дерево после:
    //       10
    //
    //  Эталонная трасса:
    //    INSERT_CALLED → CREATE_NODE → UPDATE_HEIGHT → BALANCE_COMPUTED
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T1 — Вставка в пустое дерево")
    void testInsertIntoEmptyTree() {
        tree.insert(10);

        // При вставке в пустое место (node == null) алгоритм немедленно возвращает
        // новый узел — UPDATE_HEIGHT и BALANCE_COMPUTED вызываются только для
        // уже существующих узлов, поднимаясь вверх по стеку рекурсии.
        // У единственного корня никакого вызывающего уровня нет → трасса = CP1+CP2.
        List<CheckPoint> expected = List.of(
                INSERT_CALLED,
                CREATE_NODE
        );

        assertEquals(expected, tree.getTrace(), "Трасса должна совпасть с эталонной");
        assertEquals(1, tree.getHeight(), "Высота дерева из одного узла = 1");
        assertTrue(tree.search(10));
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T2: Вставка меньшего ключа (уход влево, без поворота)
    //
    //  Состояние до вставки: дерево [10]
    //  Вставка: 5
    //
    //  Дерево после:
    //       10
    //      /
    //     5
    //
    //  Эталонная трасса:
    //    INSERT_CALLED → GO_LEFT → CREATE_NODE → UPDATE_HEIGHT → BALANCE_COMPUTED
    //                                          → UPDATE_HEIGHT → BALANCE_COMPUTED
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T2 — Вставка меньшего ключа (уход влево, без поворота)")
    void testInsertLeft_noRotation() {
        tree.insert(10);
        tree.insert(5);

        // Трасса: GO_LEFT → попадаем в null (CREATE_NODE, возврат нового листа) →
        // возвращаемся к узлу 10 → UPDATE_HEIGHT → BALANCE_COMPUTED (balance=1, норма).
        List<CheckPoint> expected = List.of(
                INSERT_CALLED,
                GO_LEFT,
                CREATE_NODE,
                UPDATE_HEIGHT,
                BALANCE_COMPUTED
        );

        assertEquals(expected, tree.getTrace());
        assertEquals(2, tree.getHeight());
        assertTrue(tree.search(5));
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T3: Вставка большего ключа (уход вправо, без поворота)
    //
    //  Состояние до вставки: дерево [10]
    //  Вставка: 15
    //
    //  Дерево после:
    //       10
    //         \
    //         15
    //
    //  Эталонная трасса:
    //    INSERT_CALLED → GO_RIGHT → CREATE_NODE → UPDATE_HEIGHT → BALANCE_COMPUTED
    //                                           → UPDATE_HEIGHT → BALANCE_COMPUTED
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T3 — Вставка большего ключа (уход вправо, без поворота)")
    void testInsertRight_noRotation() {
        tree.insert(10);
        tree.insert(15);

        // Трасса: GO_RIGHT → null (CREATE_NODE, возврат нового листа) →
        // возвращаемся к узлу 10 → UPDATE_HEIGHT → BALANCE_COMPUTED (balance=-1, норма).
        List<CheckPoint> expected = List.of(
                INSERT_CALLED,
                GO_RIGHT,
                CREATE_NODE,
                UPDATE_HEIGHT,
                BALANCE_COMPUTED
        );

        assertEquals(expected, tree.getTrace());
        assertEquals(2, tree.getHeight());
        assertTrue(tree.search(15));
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T4: RR-случай — одиночный левый поворот
    //
    //  Вставки: 10, 20, 30
    //
    //  Дерево до поворота (после вставки 30):
    //       10
    //         \
    //         20
    //           \
    //           30
    //
    //  После левого поворота:
    //       20
    //      /  \
    //    10   30
    //
    //  Эталонная трасса для вставки 30:
    //    INSERT_CALLED → GO_RIGHT → GO_RIGHT → CREATE_NODE
    //    → UPDATE_HEIGHT → BALANCE_COMPUTED          (узел 20, balance=-1)
    //    → UPDATE_HEIGHT → BALANCE_COMPUTED          (узел 10, balance=-2)
    //    → RIGHT_HEAVY → RR_ROTATION
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T4 — RR-случай: одиночный левый поворот (10→20→30)")
    void testRR_rotation() {
        tree.insert(10);
        tree.insert(20);
        tree.insert(30); // вызывает RR

        List<CheckPoint> expected = List.of(
                INSERT_CALLED,
                GO_RIGHT,
                GO_RIGHT,
                CREATE_NODE,
                UPDATE_HEIGHT,
                BALANCE_COMPUTED,
                UPDATE_HEIGHT,
                BALANCE_COMPUTED,
                RIGHT_HEAVY,
                RR_ROTATION
        );

        assertEquals(expected, tree.getTrace(), "RR-трасса должна совпасть с эталонной");

        // Структурные проверки после поворота
        assertEquals(2, tree.getHeight(), "Высота сбалансированного дерева [10,20,30] = 2");
        assertEquals(List.of(10, 20, 30), tree.inOrder(), "In-order обход сохраняет порядок");
        assertTrue(tree.search(10));
        assertTrue(tree.search(20));
        assertTrue(tree.search(30));
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T5: LL-случай — одиночный правый поворот
    //
    //  Вставки: 30, 20, 10
    //
    //  Дерево до поворота (после вставки 10):
    //         30
    //        /
    //       20
    //      /
    //     10
    //
    //  После правого поворота:
    //       20
    //      /  \
    //    10   30
    //
    //  Эталонная трасса для вставки 10:
    //    INSERT_CALLED → GO_LEFT → GO_LEFT → CREATE_NODE
    //    → UPDATE_HEIGHT → BALANCE_COMPUTED          (узел 20, balance=1)
    //    → UPDATE_HEIGHT → BALANCE_COMPUTED          (узел 30, balance=2)
    //    → LEFT_HEAVY → LL_ROTATION
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T5 — LL-случай: одиночный правый поворот (30→20→10)")
    void testLL_rotation() {
        tree.insert(30);
        tree.insert(20);
        tree.insert(10); // вызывает LL

        List<CheckPoint> expected = List.of(
                INSERT_CALLED,
                GO_LEFT,
                GO_LEFT,
                CREATE_NODE,
                UPDATE_HEIGHT,
                BALANCE_COMPUTED,
                UPDATE_HEIGHT,
                BALANCE_COMPUTED,
                LEFT_HEAVY,
                LL_ROTATION
        );

        assertEquals(expected, tree.getTrace(), "LL-трасса должна совпасть с эталонной");

        assertEquals(2, tree.getHeight());
        assertEquals(List.of(10, 20, 30), tree.inOrder());
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T6: LR-случай — двойной поворот (лево + право)
    //
    //  Вставки: 30, 10, 20
    //
    //  Дерево до поворота (после вставки 20):
    //         30
    //        /
    //       10
    //         \
    //         20
    //
    //  Шаг 1 — левый поворот вокруг 10:
    //         30
    //        /
    //       20
    //      /
    //     10
    //  Шаг 2 — правый поворот вокруг 30:
    //       20
    //      /  \
    //    10   30
    //
    //  Эталонная трасса для вставки 20:
    //    INSERT_CALLED → GO_LEFT → GO_RIGHT → CREATE_NODE
    //    → UPDATE_HEIGHT → BALANCE_COMPUTED          (узел 10, balance=-1)
    //    → UPDATE_HEIGHT → BALANCE_COMPUTED          (узел 30, balance=2)
    //    → LEFT_HEAVY → LR_ROTATION
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T6 — LR-случай: двойной поворот влево-вправо (30→10→20)")
    void testLR_rotation() {
        tree.insert(30);
        tree.insert(10);
        tree.insert(20); // вызывает LR

        List<CheckPoint> expected = List.of(
                INSERT_CALLED,
                GO_LEFT,
                GO_RIGHT,
                CREATE_NODE,
                UPDATE_HEIGHT,
                BALANCE_COMPUTED,
                UPDATE_HEIGHT,
                BALANCE_COMPUTED,
                LEFT_HEAVY,
                LR_ROTATION
        );

        assertEquals(expected, tree.getTrace(), "LR-трасса должна совпасть с эталонной");

        assertEquals(2, tree.getHeight());
        assertEquals(List.of(10, 20, 30), tree.inOrder());
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T7: RL-случай — двойной поворот (право + лево)
    //
    //  Вставки: 10, 30, 20
    //
    //  Дерево до поворота (после вставки 20):
    //       10
    //         \
    //         30
    //        /
    //       20
    //
    //  Шаг 1 — правый поворот вокруг 30:
    //       10
    //         \
    //         20
    //           \
    //           30
    //  Шаг 2 — левый поворот вокруг 10:
    //       20
    //      /  \
    //    10   30
    //
    //  Эталонная трасса для вставки 20:
    //    INSERT_CALLED → GO_RIGHT → GO_LEFT → CREATE_NODE
    //    → UPDATE_HEIGHT → BALANCE_COMPUTED          (узел 30, balance=1)
    //    → UPDATE_HEIGHT → BALANCE_COMPUTED          (узел 10, balance=-2)
    //    → RIGHT_HEAVY → RL_ROTATION
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T7 — RL-случай: двойной поворот вправо-влево (10→30→20)")
    void testRL_rotation() {
        tree.insert(10);
        tree.insert(30);
        tree.insert(20); // вызывает RL

        List<CheckPoint> expected = List.of(
                INSERT_CALLED,
                GO_RIGHT,
                GO_LEFT,
                CREATE_NODE,
                UPDATE_HEIGHT,
                BALANCE_COMPUTED,
                UPDATE_HEIGHT,
                BALANCE_COMPUTED,
                RIGHT_HEAVY,
                RL_ROTATION
        );

        assertEquals(expected, tree.getTrace(), "RL-трасса должна совпасть с эталонной");

        assertEquals(2, tree.getHeight());
        assertEquals(List.of(10, 20, 30), tree.inOrder());
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T8: Вставка дубликата
    //
    //  Состояние до: дерево [10]
    //  Вставка: 10 (дубликат)
    //
    //  Эталонная трасса:
    //    INSERT_CALLED → DUPLICATE_KEY
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T8 — Вставка дубликата: ключ уже существует")
    void testDuplicateKey() {
        tree.insert(10);
        tree.insert(10); // дубликат

        List<CheckPoint> expected = List.of(
                INSERT_CALLED,
                DUPLICATE_KEY
        );

        assertEquals(expected, tree.getTrace(), "При дубликате трасса должна быть CP1→CP5");
        assertEquals(1, tree.getHeight(), "Дерево не должно измениться");
        assertEquals(List.of(10), tree.inOrder());
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T9: Инвариант АВЛ-дерева — высота O(log n) после серии вставок
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T9 — Высота дерева из 7 элементов не превышает 3 (O(log n))")
    void testHeightBound() {
        for (int key : new int[]{50, 30, 70, 20, 40, 60, 80}) {
            tree.insert(key);
        }
        // Идеально сбалансированное дерево из 7 узлов имеет высоту 3
        assertTrue(tree.getHeight() <= 3,
                "Высота сбалансированного дерева из 7 элементов ≤ 3, actual=" + tree.getHeight());
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T10: Поиск — нашёл и не нашёл
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T10 — Поиск: существующий и несуществующий ключи")
    void testSearch() {
        for (int key : new int[]{10, 20, 5}) {
            tree.insert(key);
        }
        assertTrue(tree.search(10), "10 должен быть найден");
        assertTrue(tree.search(20), "20 должен быть найден");
        assertTrue(tree.search(5),  "5 должен быть найден");
        assertFalse(tree.search(99), "99 не должен быть найден");
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T11: In-order обход возвращает отсортированный список
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T11 — In-order обход всегда даёт отсортированную последовательность")
    void testInOrderSorted() {
        int[] keys = {40, 20, 60, 10, 30, 50, 70};
        for (int key : keys) {
            tree.insert(key);
        }
        List<Integer> order = tree.inOrder();
        for (int i = 0; i < order.size() - 1; i++) {
            assertTrue(order.get(i) < order.get(i + 1),
                    "In-order должен быть возрастающим: " + order.get(i) + " >= " + order.get(i + 1));
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T12: clearTrace() — явная очистка журнала трассировки
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T12 — clearTrace() полностью очищает журнал")
    void testClearTrace() {
        tree.insert(10);
        assertFalse(tree.getTrace().isEmpty(), "После вставки журнал не должен быть пустым");
        tree.clearTrace();
        assertTrue(tree.getTrace().isEmpty(), "После clearTrace() журнал должен быть пустым");
    }

    // ─────────────────────────────────────────────────────────────────────────
    // T13: Поиск в пустом дереве
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    @DisplayName("T13 — Поиск в пустом дереве возвращает false")
    void testSearchInEmptyTree() {
        assertFalse(tree.search(42), "Поиск в пустом дереве должен вернуть false");
        assertEquals(0, tree.getHeight(), "Высота пустого дерева = 0");
    }
}

