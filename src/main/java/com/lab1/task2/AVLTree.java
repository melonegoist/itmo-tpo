package com.lab1.task2;

import java.util.ArrayList;
import java.util.List;

/**
 * АВЛ-дерево
 *
 * <p>При каждой операции insert() в список {@link #trace} добавляются
 * константы {@link CheckPoint}, соответствующие пройденным ветвям кода.
 * Это позволяет в тестах верифицировать последовательность решений,
 * принятых алгоритмом, для конкретного набора входных данных.
 *
 * <p>Поддерживаемые операции:
 * <ul>
 *   <li>{@link #insert(int)}   — вставка ключа</li>
 *   <li>{@link #search(int)}   — поиск ключа</li>
 *   <li>{@link #getHeight()}   — высота дерева</li>
 *   <li>{@link #inOrder()}     — обход в порядке возрастания</li>
 *   <li>{@link #clearTrace()}  — сброс журнала трассировки</li>
 * </ul>
 */
public class AVLTree {

    private AVLNode root;

    // Журнал характерных точек последней операции insert().
    private final List<CheckPoint> trace = new ArrayList<>();

    public void insert(int key) {
        trace.clear();
        trace.add(CheckPoint.INSERT_CALLED);          // CP1
        root = insertRec(root, key);
    }

    public boolean search(int key) {
        return searchRec(root, key);
    }

    public int getHeight() {
        return height(root);
    }

    public List<Integer> inOrder() {
        List<Integer> result = new ArrayList<>();
        inOrderRec(root, result);
        return result;
    }

    public List<CheckPoint> getTrace() {
        return List.copyOf(trace);
    }

    public void clearTrace() {
        trace.clear();
    }


    private AVLNode insertRec(AVLNode node, int key) {

        // CP2 — нашли пустое место, создаём новый узел
        if (node == null) {
            trace.add(CheckPoint.CREATE_NODE);
            return new AVLNode(key);
        }

        if (key < node.key) {
            trace.add(CheckPoint.GO_LEFT);            // CP3
            node.left = insertRec(node.left, key);
        } else if (key > node.key) {
            trace.add(CheckPoint.GO_RIGHT);           // CP4
            node.right = insertRec(node.right, key);
        } else {
            trace.add(CheckPoint.DUPLICATE_KEY);      // CP5
            return node;
        }

        // CP6 — обновляем высоту текущего узла
        node.height = 1 + Math.max(height(node.left), height(node.right));
        trace.add(CheckPoint.UPDATE_HEIGHT);

        // CP7 — вычисляем коэффициент балансировки
        int balance = getBalance(node);
        trace.add(CheckPoint.BALANCE_COMPUTED);

        // ── Левое поддерево перевешивает ─────────────────────────────
        if (balance > 1) {
            trace.add(CheckPoint.LEFT_HEAVY);         // CP8

            if (key < node.left.key) {
                // CP9: LL-случай → одиночный правый поворот
                trace.add(CheckPoint.LL_ROTATION);
                return rotateRight(node);
            } else {
                // CP10: LR-случай → сначала левый поворот левого потомка,
                //                    затем правый поворот текущего узла
                trace.add(CheckPoint.LR_ROTATION);
                node.left = rotateLeft(node.left);
                return rotateRight(node);
            }
        }

        // ── Правое поддерево перевешивает ────────────────────────────
        if (balance < -1) {
            trace.add(CheckPoint.RIGHT_HEAVY);        // CP11

            if (key > node.right.key) {
                // CP12: RR-случай → одиночный левый поворот
                trace.add(CheckPoint.RR_ROTATION);
                return rotateLeft(node);
            } else {
                // CP13: RL-случай → сначала правый поворот правого потомка,
                //                    затем левый поворот текущего узла
                trace.add(CheckPoint.RL_ROTATION);
                node.right = rotateRight(node.right);
                return rotateLeft(node);
            }
        }

        return node;
    }

    private AVLNode rotateRight(AVLNode y) {
        AVLNode x  = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left  = t2;

        y.height = 1 + Math.max(height(y.left), height(y.right));
        x.height = 1 + Math.max(height(x.left), height(x.right));

        return x;
    }

    private AVLNode rotateLeft(AVLNode x) {
        AVLNode y  = x.right;
        AVLNode t2 = y.left;

        y.left  = x;
        x.right = t2;

        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));

        return y;
    }


    private int height(AVLNode node) {
        return (node == null) ? 0 : node.height;
    }

    private int getBalance(AVLNode node) {
        return height(node.left) - height(node.right);
    }

    private boolean searchRec(AVLNode node, int key) {
        if (node == null) return false;
        if (key == node.key) return true;
        return (key < node.key) ? searchRec(node.left, key) : searchRec(node.right, key);
    }

    private void inOrderRec(AVLNode node, List<Integer> result) {
        if (node == null) return;
        inOrderRec(node.left, result);
        result.add(node.key);
        inOrderRec(node.right, result);
    }
}

