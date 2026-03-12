package com.lab1.task3;

/**
 * Состояния персонажа (Зафода Библброкса и других).
 *
 * <pre>
 *                startTravel()
 *  IDLE ──────────────────────► TRAVELING
 *   ▲  ▲                            │
 *   │  └────────────────────────────┘
 *   │            arrive()
 *   │
 *   │   govern()                stopGoverning()
 *   └──────────► GOVERNING ──────────────────────► IDLE
 *
 *   any ──────► RESTING ──── wakeUp() ──────────► IDLE
 * </pre>
 */
public enum PersonState {

    // Простаивает, готов к любому действию
    IDLE,

    // В пути — находится на борту катера
    TRAVELING,

    // Выполняет президентские обязанности
    GOVERNING,

    // Отдыхает
    RESTING
}

