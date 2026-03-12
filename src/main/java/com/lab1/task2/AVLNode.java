package com.lab1.task2;

/**
 * Узел АВЛ-дерева.
 */
public class AVLNode {

    /** Хранимый ключ */
    public int key;

    /** Высота поддерева с корнем в этом узле */
    public int height;

    /** Левый потомок */
    public AVLNode left;

    /** Правый потомок */
    public AVLNode right;

    public AVLNode(int key) {
        this.key    = key;
        this.height = 1;
        this.left   = null;
        this.right  = null;
    }

    @Override
    public String toString() {
        return "AVLNode{key=" + key + ", height=" + height + "}";
    }
}

