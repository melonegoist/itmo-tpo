package com.lab1.task3;

/**
 * Состояния Правительства.
 *
 * <pre>
 *                  beginPresidentChange()
 *  ACTIVE ─────────────────────────────► IN_TRANSITION
 *    ▲                                         │
 *    └─────────────────────────────────────────┘
 *               confirmNewPresident()
 *
 *  ACTIVE ────── dissolve() ──────────────────► DISSOLVED
 * </pre>
 */
public enum GovernmentState {

    // Правительство функционирует в штатном режиме
    ACTIVE,

    // Идёт процедура смены президента
    IN_TRANSITION,

    // Правительство распущено, операции невозможны
    DISSOLVED
}

